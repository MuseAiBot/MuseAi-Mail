'use strict';
const { app, BrowserWindow, WebContentsView, ipcMain, shell, session, Tray, Menu, nativeImage, nativeTheme, dialog } = require('electron');
const path = require('path'); const fs = require('fs'); const crypto = require('crypto');
const catalogLib = require('./src/lib/catalog');
const accountsLib = require('./src/lib/accounts');
const settingsLib = require('./src/lib/settings');
const policy = require('./src/lib/policy');
const layoutLib = require('./src/lib/layout');
const unreadLib = require('./src/lib/unread');

// src/catalog.json is a copy of ../services.json — re-copy when the catalog changes.
// tests/core.test.js asserts the copy is identical and every service has an icon.
const catalogServices = catalogLib.validateCatalog(JSON.parse(fs.readFileSync(path.join(__dirname, 'src', 'catalog.json'), 'utf8')));
const catalogIds = new Set(catalogServices.map((s) => s.id));

let win = null; let tray = null; let settings = null;
const views = new Map(); // accountId -> {view, lastUsed, hideTimer, reloadTried}
const unreadByAccount = {};
const paneErrors = {}; const liveUrls = {}; // accountId -> {code, description, url, at}
const recentDownloads = []; // newest first, capped
const SURF_ID = 'surf-fed-instance';
const surfAccount = { id: SURF_ID, serviceId: 'surf-fed', label: 'Surf Fed' };
const surfService = { id: 'surf-fed', name: 'Surf Fed', webmailUrl: 'https://www.fedpromptly.com/', color: '#2563eb', initials: 'SF', domains: [] };
const HIDE_GRACE_MS = 60000;
// Dark mode for every instance: invert the white webmail, flip media back.
// Blue-tinted so it matches the app instead of a flat grey invert.
const DARK_CSS = `
html { background: #07101f !important; filter: invert(0.92) hue-rotate(185deg) saturate(0.82) brightness(0.94) !important; }
img, video, canvas, picture, svg image { filter: invert(1) hue-rotate(180deg) !important; }
`;
const darkCssKeys = new Map();
function accountById(id) {
  if (id === SURF_ID) return surfAccount;
  return settings ? settings.accounts.find((a) => a.id === id) : null;
}
function darkFor(accountId) {
  return accountsLib.effectiveDarkMode(accountById(accountId), settings && settings.darkMode);
}
async function applyDark(accountId, wc) {
  try {
    const old = darkCssKeys.get(accountId);
    if (old) { await wc.removeInsertedCSS(old); darkCssKeys.delete(accountId); }
    if (darkFor(accountId)) darkCssKeys.set(accountId, await wc.insertCSS(DARK_CSS));
  } catch { darkCssKeys.delete(accountId); /* page navigating; dom-ready reapplies */ }
}
const sessionsReady = new Set();

function settingsFile() { return path.join(app.getPath('userData'), 'settings.json'); }
function allServices() { return [...catalogServices, ...settings.customServices]; }
function serviceOf(account) { if (account.id === SURF_ID) return surfService; return catalogLib.byId(allServices()).get(account.serviceId); }
function publicState() {
  return {
    version: app.getVersion(), services: allServices(), accounts: settings.accounts,
    mode: settings.mode, paneAccountIds: settings.paneAccountIds, activePane: settings.activePane,
    ratios: settings.ratios, expandedServiceIds: settings.expandedServiceIds,
    unread: { ...unreadByAccount }, liveAccountIds: [...views.keys()],
    darkMode: settings.darkMode, theme: settings.theme, mailList: settings.mailList, surfUrl: settings.surfUrl, surfId: SURF_ID,
    paneErrors: { ...paneErrors }, errors: { ...paneErrors }, liveUrls: { ...liveUrls }, recentDownloads: recentDownloads.slice(0, 10),
  };
}
function pushState() {
  if (win && !win.isDestroyed()) win.webContents.send('state:changed', publicState());
  updateTray();
}
function persistAndPush() {
  settingsLib.saveSettings(settingsFile(), settings);
  pushState();
}
function updateTray() {
  const total = unreadLib.totalUnread(unreadByAccount);
  if (tray) tray.setToolTip(total ? `MuseAi-Mail — ${total} unread` : 'MuseAi-Mail');
  try { if (app.setBadgeCount) app.setBadgeCount(total); } catch { /* unsupported */ }
}
// Plain Chrome UA: strip the Electron and app-name tokens Google's embedded
// sign-in refusal keys on. Derived from the real Chromium version at runtime.
function chromeUserAgent() {
  return app.userAgentFallback
    .replace(/\sElectron\/[\d.]+/i, '')
    .replace(new RegExp(`\\s${app.getName().replace(/[.*+?^${}()|[\]\\]/g, '\\$&')}\\/[\\d.]+`, 'i'), '')
    .replace(/\s{2,}/g, ' ').trim();
}
function openExternalHttps(url) {
  if (policy.isHttpsExternalUrl(url)) { shell.openExternal(url); return true; }
  return false;
}

function prepareSession(account) {
  const partition = accountsLib.partitionFor(account.id);
  const ses = session.fromPartition(partition);
  if (sessionsReady.has(partition)) return ses;
  sessionsReady.add(partition);
  const accountId = account.id;
  const svcNow = () => { const a = accountById(accountId); return a ? serviceOf(a) : null; };
  ses.setPermissionRequestHandler((_wc, permission, cb, details) => {
    cb(policy.permissionDecision(permission, details && details.requestingUrl, svcNow()));
  });
  ses.setPermissionCheckHandler((_wc, permission, requestingOrigin) => {
    return policy.permissionDecision(permission, requestingOrigin, svcNow());
  });
  ses.on('will-download', async (_e, item) => {
    const filename = policy.sanitizeDownloadName(item.getFilename());
    if (policy.isExecutableDownload(filename)) {
      try { item.pause(); } catch { /* noop */ }
      const choice = win && !win.isDestroyed()
        ? await dialog.showMessageBox(win, {
          type: 'warning', buttons: ['Cancel download', 'Save anyway'], defaultId: 0, cancelId: 0,
          title: 'Executable download', message: `Save executable file "${filename}"?`,
          detail: 'Mail attachments that run programs are a common malware route. Only save this if you expected it.',
        })
        : { response: 0 };
      if (choice.response !== 1) { item.cancel(); return; }
      try { item.resume(); } catch { /* noop */ }
    }
    const dir = path.join(app.getPath('downloads'), 'MuseAi-Mail');
    fs.mkdirSync(dir, { recursive: true });
    const savePath = path.join(dir, policy.uniqueDownloadName(dir, filename, (p) => fs.existsSync(p)));
    item.setSavePath(savePath);
    item.once('done', (_ev, state) => {
      const record = { accountId, filename: path.basename(savePath), path: savePath, state, at: new Date().toISOString() };
      recentDownloads.unshift(record); recentDownloads.length = Math.min(recentDownloads.length, 20);
      if (win && !win.isDestroyed()) win.webContents.send('download:done', record);
      pushState();
    });
  });
  return ses;
}

function setPaneError(accountId, error) {
  if (error) paneErrors[accountId] = error; else delete paneErrors[accountId];
  if (win && !win.isDestroyed()) win.webContents.send('pane:error', { accountId, error: error || null });
  pushState();
}
function guardNavigation(wc, account) {
  const svc = () => serviceOf(account);
  const allowed = (url) => account.id === SURF_ID ? policy.isHttpsExternalUrl(url) || url === 'about:blank' : policy.isAllowedNavigation(url, svc());
  const block = (e, url) => { e.preventDefault(); openExternalHttps(url); };
  wc.on('will-navigate', (e, url) => { if (!allowed(url)) block(e, url); });
  wc.on('will-redirect', (e, url) => { if (!allowed(url)) block(e, url); });
  wc.on('will-frame-navigate', (e, url, isMainFrame) => {
    if (isMainFrame) { if (!allowed(url)) block(e, url); }
    else if (!policy.isHttpsExternalUrl(url) && url !== 'about:blank') e.preventDefault();
  });
  wc.setWindowOpenHandler(({ url }) => {
    if (allowed(url)) openPopupWindow(account, url); // auth popups keep opener flow, inbox stays put
    else openExternalHttps(url);
    return { action: 'deny' };
  });
  wc.on('dom-ready', () => applyDark(account.id, wc));
  const onNavigate = (_e, url) => {
    if (url && liveUrls[account.id] !== url) { liveUrls[account.id] = url; pushState(); }
    if (paneErrors[account.id]) setPaneError(account.id, null);
    if (account.id === SURF_ID) {
      const clean = policy.persistableUrl(url); // never persist query strings
      if (clean && clean !== settings.surfUrl) { settings.surfUrl = clean; persistAndPush(); }
    }
  };
  wc.on('did-navigate', onNavigate);
  wc.on('did-navigate-in-page', onNavigate);
  wc.on('did-fail-load', (_e, errorCode, errorDescription, validatedURL, isMainFrame) => {
    if (!isMainFrame || errorCode === -3) return; // -3 = aborted, normal on redirects
    setPaneError(account.id, { code: errorCode, description: errorDescription, url: validatedURL, at: new Date().toISOString() });
  });
  wc.on('render-process-gone', (_e, details) => {
    setPaneError(account.id, { code: 'renderer-gone', description: `Pane crashed (${details && details.reason || 'unknown'})`, url: wc.getURL(), at: new Date().toISOString() });
    const entry = views.get(account.id);
    if (entry && !entry.reloadTried) { entry.reloadTried = true; setTimeout(() => { try { wc.reload(); } catch { /* gone */ } }, 1000); }
  });
  wc.on('page-title-updated', (_e, title) => {
    const n = unreadLib.parseUnread(title);
    if (unreadByAccount[account.id] !== n) { unreadByAccount[account.id] = n; pushState(); }
  });
  attachShortcuts(wc);
}
function openPopupWindow(account, url) {
  prepareSession(account);
  const popup = new BrowserWindow({
    width: 900, height: 700, parent: win || undefined, backgroundColor: '#07101f',
    title: `${account.label || 'MuseAi-Mail'} — sign-in`, autoHideMenuBar: true,
    webPreferences: {
      partition: accountsLib.partitionFor(account.id),
      contextIsolation: true, nodeIntegration: false, sandbox: true, webviewTag: false,
    },
  });
  popup.webContents.setUserAgent(chromeUserAgent());
  guardNavigation(popup.webContents, account);
  popup.loadURL(url);
  return popup;
}
function attachShortcuts(wc) {
  wc.on('before-input-event', (e, input) => {
    if (input.type !== 'keyDown' || !(input.control || input.meta) || input.alt) return;
    const key = String(input.key || '').toLowerCase();
    let payload = null;
    if (/^[1-9]$/.test(key)) payload = { action: 'switch-account', index: Number(key) - 1 };
    else if (key === 'k') payload = { action: 'command-palette' };
    else if (key === 'tab') payload = { action: input.shift ? 'cycle-pane-back' : 'cycle-pane' };
    else if (key === 'b') payload = { action: 'toggle-botted' };
    else if (key === 'd') payload = { action: 'toggle-dark' };
    else if (key === 't') payload = { action: 'surf-fed' };
    if (payload) {
      e.preventDefault();
      if (win && !win.isDestroyed()) win.webContents.send('shortcut', payload);
    }
  });
}

function ensureView(account) {
  const existing = views.get(account.id);
  if (existing) {
    existing.lastUsed = Date.now();
    if (existing.hideTimer) { clearTimeout(existing.hideTimer); existing.hideTimer = null; }
    try { existing.view.webContents.setAudioMuted(false); } catch { /* gone */ }
    return existing.view;
  }
  prepareSession(account);
  const view = new WebContentsView({
    webPreferences: {
      partition: accountsLib.partitionFor(account.id),
      contextIsolation: true, nodeIntegration: false, sandbox: true, webviewTag: false,
    },
  });
  view.webContents.setUserAgent(chromeUserAgent());
  guardNavigation(view.webContents, account);
  const svc = serviceOf(account);
  view.webContents.setBackgroundColor('#07101f');
  view.webContents.loadURL(account.id === SURF_ID ? settings.surfUrl : (svc ? svc.webmailUrl : 'about:blank'));
  views.set(account.id, { view, lastUsed: Date.now(), hideTimer: null, reloadTried: false });
  return view;
}
function hibernate(accountId) {
  const entry = views.get(accountId);
  if (!entry) return;
  if (entry.hideTimer) clearTimeout(entry.hideTimer);
  try { if (win) win.contentView.removeChildView(entry.view); } catch { /* already removed */ }
  try { entry.view.webContents.close(); } catch { /* gone */ }
  darkCssKeys.delete(accountId);
  views.delete(accountId);
}
// rects: [{accountId,x,y,width,height}] from renderer pane placeholders, max 3 live (LRU).
function applyLayout(rects) {
  if (!win || win.isDestroyed()) return;
  const wanted = rects.slice(0, layoutLib.MAX_LIVE_VIEWS);
  const keep = wanted.map((r) => r.accountId);
  const oldestFirst = [...views.entries()].sort((a, b) => a[1].lastUsed - b[1].lastUsed).map(([id]) => id);
  for (const id of layoutLib.evictions(oldestFirst, keep)) hibernate(id);
  for (const [id, entry] of [...views.entries()]) if (!keep.includes(id)) {
    try { win.contentView.removeChildView(entry.view); } catch { /* noop */ }
    try { entry.view.webContents.setAudioMuted(true); } catch { /* gone */ }
    if (!entry.hideTimer) entry.hideTimer = setTimeout(() => hibernate(id), HIDE_GRACE_MS);
  }
  for (const rect of wanted) {
    const account = accountById(rect.accountId);
    if (!account) continue;
    const view = ensureView(account);
    if (!win.contentView.children.includes(view)) win.contentView.addChildView(view);
    view.setBounds({ x: Math.round(rect.x), y: Math.round(rect.y), width: Math.max(0, Math.round(rect.width)), height: Math.max(0, Math.round(rect.height)) });
    views.get(account.id).lastUsed = Date.now();
  }
}

function createWindow() {
  win = new BrowserWindow({
    width: 1280, height: 860, minWidth: 760, minHeight: 520, backgroundColor: '#070a14',
    title: 'MuseAi-Mail', icon: path.join(__dirname, 'assets', 'icon.png'), autoHideMenuBar: true,
    webPreferences: {
      preload: path.join(__dirname, 'preload.js'),
      contextIsolation: true, nodeIntegration: false, sandbox: true, webviewTag: false,
    },
  });
  win.webContents.on('will-navigate', (e) => e.preventDefault()); // chrome never navigates
  win.webContents.setWindowOpenHandler(() => ({ action: 'deny' }));
  attachShortcuts(win.webContents);
  win.loadFile(path.join(__dirname, 'renderer', 'index.html'));
  win.on('close', (e) => {
    if (settings.minimizeToTray && !app.isQuitting) { e.preventDefault(); win.hide(); }
  });
  win.on('closed', () => { win = null; });
}

function setupTray() {
  const img = nativeImage.createFromPath(path.join(__dirname, 'assets', 'icon.png'));
  tray = new Tray(img.isEmpty() ? img : img.resize({ width: 16, height: 16 }));
  tray.setContextMenu(Menu.buildFromTemplate([
    { label: 'Show MuseAi-Mail', click: () => { if (win) { win.show(); win.focus(); } else createWindow(); } },
    { type: 'separator' },
    { label: 'Quit', click: () => { app.isQuitting = true; app.quit(); } },
  ]));
  tray.on('click', () => { if (!win) createWindow(); else if (win.isVisible()) win.hide(); else { win.show(); win.focus(); } });
  updateTray();
}

// --- IPC: sender must be our chrome window; args validated per handler. ---
function guardSender(e) { if (!win || e.sender.id !== win.webContents.id) throw new Error('untrusted sender'); }
function str(v, max = 200) { if (typeof v !== 'string' || v.length > max) throw new Error('bad string arg'); return v; }
function compareVersions(a, b) {
  const pa = String(a).replace(/^v/, '').split('.').map((n) => parseInt(n, 10) || 0);
  const pb = String(b).replace(/^v/, '').split('.').map((n) => parseInt(n, 10) || 0);
  for (let i = 0; i < Math.max(pa.length, pb.length); i++) {
    if ((pa[i] || 0) !== (pb[i] || 0)) return (pa[i] || 0) - (pb[i] || 0);
  }
  return 0;
}

function registerIpc() {
  ipcMain.handle('state:get', (e) => { guardSender(e); return publicState(); });
  ipcMain.handle('account:add', (e, serviceId) => {
    guardSender(e); str(serviceId, 80);
    const svc = catalogLib.byId(allServices()).get(serviceId);
    if (!svc) throw new Error('unknown service');
    const account = accountsLib.createAccount(svc, settings.accounts, crypto.randomUUID());
    settings.accounts.push(account);
    if (!settings.expandedServiceIds.includes(serviceId)) settings.expandedServiceIds.push(serviceId);
    settings.paneAccountIds[settings.activePane] = account.id;
    persistAndPush(); return publicState();
  });
  ipcMain.handle('account:rename', (e, id, label) => {
    guardSender(e); str(id, 80); str(label, 100);
    settings.accounts = accountsLib.renameAccount(settings.accounts, id, label);
    persistAndPush(); return publicState();
  });
  ipcMain.handle('account:setDarkMode', (e, id, value) => {
    guardSender(e); str(id, 80);
    if (value !== true && value !== false && value !== null) throw new Error('bad darkMode value');
    settings.accounts = accountsLib.setAccountDarkMode(settings.accounts, id, value);
    const entry = views.get(id);
    if (entry) applyDark(id, entry.view.webContents);
    persistAndPush(); return publicState();
  });
  ipcMain.handle('account:delete', async (e, id) => {
    guardSender(e); str(id, 80);
    const account = settings.accounts.find((a) => a.id === id);
    if (!account) throw new Error('account not found');
    hibernate(id);
    settings.accounts = settings.accounts.filter((a) => a.id !== id);
    settings.paneAccountIds = settings.paneAccountIds.filter((x) => x !== id);
    if (!settings.paneAccountIds.length && settings.accounts.length) settings.paneAccountIds = [settings.accounts[0].id];
    delete unreadByAccount[id]; delete paneErrors[id];
    const partition = accountsLib.partitionFor(id);
    const ses = session.fromPartition(partition); // wipe its isolated session
    await ses.clearStorageData(); await ses.clearCache();
    try { await ses.clearAuthCache(); } catch { /* unsupported */ }
    sessionsReady.delete(partition);
    persistAndPush(); return publicState();
  });
  ipcMain.handle('service:addCustom', (e, name, url) => {
    guardSender(e); str(name, 100); str(url, 500);
    const svc = accountsLib.makeCustomService(name, url, crypto.randomUUID().slice(0, 8));
    settings.customServices.push(svc);
    const account = accountsLib.createAccount(svc, settings.accounts, crypto.randomUUID());
    settings.accounts.push(account); settings.expandedServiceIds.push(svc.id);
    settings.paneAccountIds[settings.activePane] = account.id;
    persistAndPush(); return publicState();
  });
  ipcMain.handle('ui:set', (e, patch) => {
    guardSender(e);
    if (!patch || typeof patch !== 'object') throw new Error('bad patch');
    if (patch.mode !== undefined) {
      if (!settingsLib.MODES.includes(patch.mode)) throw new Error('bad mode');
      settings.mode = patch.mode;
    }
    if (patch.paneAccountIds !== undefined) {
      if (!Array.isArray(patch.paneAccountIds) || patch.paneAccountIds.length > 3) throw new Error('bad panes');
      const ids = new Set(settings.accounts.map((a) => a.id));
      settings.paneAccountIds = [...new Set(patch.paneAccountIds.filter((id) => ids.has(id)))];
    }
    if (patch.activePane !== undefined) settings.activePane = Math.min(2, Math.max(0, Number(patch.activePane) || 0));
    if (patch.ratios !== undefined) {
      if (!Array.isArray(patch.ratios) || patch.ratios.length !== 2) throw new Error('bad ratios');
      settings.ratios = patch.ratios.map((r) => layoutLib.clampRatio(r));
    }
    if (patch.expandedServiceIds !== undefined) {
      if (!Array.isArray(patch.expandedServiceIds)) throw new Error('bad expanded');
      settings.expandedServiceIds = [...new Set(patch.expandedServiceIds.filter((x) => typeof x === 'string'))].slice(0, 200);
    }
    if (patch.darkMode !== undefined) {
      settings.darkMode = patch.darkMode === true;
      nativeTheme.themeSource = settings.darkMode ? 'dark' : 'system';
      for (const [id, entry] of views) applyDark(id, entry.view.webContents);
    }
    if (patch.mailList !== undefined) {
      if (!['human', 'botted'].includes(patch.mailList)) throw new Error('bad mailList');
      settings.mailList = patch.mailList;
    }
    if (patch.theme !== undefined) {
      if (!settingsLib.THEMES.includes(patch.theme)) throw new Error('bad theme');
      settings.theme = patch.theme;
    }
    if (patch.surfUrl !== undefined) {
      const url = policy.normalizeSurfInput(str(patch.surfUrl, 2000)); // https-only
      settings.surfUrl = policy.persistableUrl(url) || settings.surfUrl; // no query persisted
      const entry = views.get(SURF_ID);
      if (entry) entry.view.webContents.loadURL(url);
    }
    persistAndPush(); return publicState();
  });
  ipcMain.handle('view:layout', (e, rects) => {
    guardSender(e);
    if (!Array.isArray(rects) || rects.length > 3) throw new Error('bad layout');
    for (const r of rects) {
      str(r.accountId, 80);
      for (const k of ['x', 'y', 'width', 'height']) if (!Number.isFinite(r[k]) || r[k] < 0 || r[k] > 10000) throw new Error('bad rect');
    }
    applyLayout(rects); return true;
  });
  ipcMain.handle('view:action', (e, accountId, action) => {
    guardSender(e); str(accountId, 80); str(action, 20);
    const entry = views.get(accountId);
    const account = accountById(accountId);
    if (!account) throw new Error('account not found');
    if (action === 'external') {
      if (entry) return openExternalHttps(entry.view.webContents.getURL());
      const s = serviceOf(account); return s ? openExternalHttps(s.webmailUrl) : false;
    }
    if (!entry) return false;
    const wc = entry.view.webContents;
    if (action === 'reload') { entry.reloadTried = false; wc.reload(); }
    else if (action === 'back' && wc.canGoBack()) wc.goBack();
    else if (action === 'forward' && wc.canGoForward()) wc.goForward();
    else if (action === 'home') { const s = serviceOf(account); if (s) wc.loadURL(accountId === SURF_ID ? 'https://www.fedpromptly.com/' : s.webmailUrl); }
    else return false;
    return true;
  });
  ipcMain.handle('surf:clearSession', async (e) => {
    guardSender(e);
    hibernate(SURF_ID);
    const partition = accountsLib.partitionFor(SURF_ID);
    const ses = session.fromPartition(partition);
    await ses.clearStorageData(); await ses.clearCache();
    try { await ses.clearAuthCache(); } catch { /* unsupported */ }
    sessionsReady.delete(partition);
    settings.surfUrl = 'https://www.fedpromptly.com/';
    persistAndPush(); return publicState();
  });
  ipcMain.handle('app:openExternal', (e, url) => {
    guardSender(e); str(url, 2000);
    return openExternalHttps(url);
  });
  // Update check only: report the latest GitHub release, never auto-install.
  ipcMain.handle('update:check', async (e) => {
    guardSender(e);
    const current = app.getVersion();
    const ctrl = new AbortController();
    const timer = setTimeout(() => ctrl.abort(), 10000);
    try {
      const res = await fetch('https://api.github.com/repos/MuseAiBot/MuseAi-Mail/releases/latest', {
        headers: { 'User-Agent': 'MuseAi-Mail', Accept: 'application/vnd.github+json' },
        signal: ctrl.signal,
      });
      if (!res.ok) throw new Error(`update check failed: HTTP ${res.status}`);
      const rel = await res.json();
      const latest = String(rel.tag_name || '').replace(/^v/, '');
      return {
        current, latest, updateAvailable: !!latest && compareVersions(latest, current) > 0,
        name: rel.name || rel.tag_name || '', url: rel.html_url || '',
        publishedAt: rel.published_at || null,
        assets: Array.isArray(rel.assets) ? rel.assets.map((a) => ({ name: a.name, url: a.browser_download_url, size: a.size })) : [],
      };
    } finally { clearTimeout(timer); }
  });
}

if (!app.requestSingleInstanceLock()) app.quit();
else {
  app.on('second-instance', () => { if (win) { if (win.isMinimized()) win.restore(); win.show(); win.focus(); } });
  app.whenReady().then(() => {
    const file = settingsFile();
    let corrupt = false;
    try { if (fs.existsSync(file)) JSON.parse(fs.readFileSync(file, 'utf8')); } catch { corrupt = true; }
    settings = settingsLib.loadSettings(file, accountsLib.defaultAccounts(() => crypto.randomUUID()), catalogIds);
    if (!corrupt) settingsLib.saveSettings(file, settings); // corrupt file preserved as .bak, not overwritten at boot
    nativeTheme.themeSource = settings.darkMode ? 'dark' : 'system';
    registerIpc(); createWindow(); setupTray();
    app.on('activate', () => { if (!win) createWindow(); else win.show(); });
  });
  app.on('before-quit', () => { app.isQuitting = true; });
  app.on('window-all-closed', () => { if (process.platform !== 'darwin' && !settings?.minimizeToTray) app.quit(); });
}
