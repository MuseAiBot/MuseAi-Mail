'use strict';
const { app, BrowserWindow, WebContentsView, ipcMain, shell, session, Tray, Menu, nativeImage } = require('electron');
const path = require('path'); const fs = require('fs'); const crypto = require('crypto');
const catalogLib = require('./src/lib/catalog');
const accountsLib = require('./src/lib/accounts');
const settingsLib = require('./src/lib/settings');
const policy = require('./src/lib/policy');
const layoutLib = require('./src/lib/layout');
const unreadLib = require('./src/lib/unread');

// src/catalog.json is a copy of ../services.json — re-copy when the catalog changes.
const catalogServices = catalogLib.validateCatalog(JSON.parse(fs.readFileSync(path.join(__dirname, 'src', 'catalog.json'), 'utf8')));

let win = null; let tray = null; let settings = null;
const views = new Map(); // accountId -> {view, lastUsed}
const unreadByAccount = {};
const SURF_ID = '__surf_fed__';
const surfAccount = { id: SURF_ID, serviceId: 'surf-fed', label: 'Surf Fed' };
const surfService = { id: 'surf-fed', name: 'Surf Fed', webmailUrl: 'https://www.fedpromptly.com/', color: '#2563eb', initials: 'SF', domains: [] };
// Dark mode for every instance: invert the white webmail, flip media back.
// Blue-tinted so it matches the app instead of a flat grey invert.
const DARK_CSS = `
html { background: #07101f !important; filter: invert(0.92) hue-rotate(185deg) saturate(0.82) brightness(0.94) !important; }
img, video, canvas, picture, svg image { filter: invert(1) hue-rotate(180deg) !important; }
`;
const darkCssKeys = new Map();
async function applyDark(accountId, wc) {
  try {
    const old = darkCssKeys.get(accountId);
    if (old) { await wc.removeInsertedCSS(old); darkCssKeys.delete(accountId); }
    if (settings.darkMode) darkCssKeys.set(accountId, await wc.insertCSS(DARK_CSS));
  } catch { /* page navigating; dom-ready reapplies */ }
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
  };
}
function persistAndPush() {
  settingsLib.saveSettings(settingsFile(), settings);
  if (win && !win.isDestroyed()) win.webContents.send('state:changed', publicState());
  updateTray();
}
function updateTray() {
  const total = unreadLib.totalUnread(unreadByAccount);
  if (tray) tray.setToolTip(total ? `MuseAi-Mail — ${total} unread` : 'MuseAi-Mail');
  try { if (app.setBadgeCount) app.setBadgeCount(total); } catch { /* unsupported */ }
}

function prepareSession(account) {
  const partition = accountsLib.partitionFor(account.id);
  if (sessionsReady.has(partition)) return session.fromPartition(partition);
  sessionsReady.add(partition);
  const ses = session.fromPartition(partition);
  ses.setPermissionRequestHandler((_wc, permission, cb, details) => {
    const svc = serviceOf(account);
    cb(policy.permissionDecision(permission, details && details.requestingUrl, svc));
  });
  ses.on('will-download', (_e, item) => {
    const dir = path.join(app.getPath('downloads'), 'MuseAi-Mail');
    fs.mkdirSync(dir, { recursive: true });
    item.setSavePath(path.join(dir, policy.uniqueDownloadName(dir, item.getFilename(), (p) => fs.existsSync(p))));
  });
  return ses;
}

function guardNavigation(wc, account) {
  const svc = () => serviceOf(account);
  const allowed = (url) => account.id === SURF_ID ? /^https?:\/\//.test(url) : policy.isAllowedNavigation(url, svc());
  wc.on('will-navigate', (e, url) => {
    if (!allowed(url)) { e.preventDefault(); if (/^https?:/.test(url)) shell.openExternal(url); }
  });
  wc.setWindowOpenHandler(({ url }) => {
    if (allowed(url)) wc.loadURL(url); // auth popups + Surf Fed links stay in-view
    else if (/^https?:/.test(url)) shell.openExternal(url);
    return { action: 'deny' };
  });
  wc.on('dom-ready', () => applyDark(account.id, wc));
  wc.on('did-navigate', (_e, url) => {
    if (account.id === SURF_ID && /^https?:/.test(url)) { settings.surfUrl = url; persistAndPush(); }
  });
  wc.on('page-title-updated', (_e, title) => {
    const n = unreadLib.parseUnread(title);
    if (unreadByAccount[account.id] !== n) { unreadByAccount[account.id] = n; persistAndPush(); }
  });
}

function ensureView(account) {
  const existing = views.get(account.id);
  if (existing) { existing.lastUsed = Date.now(); return existing.view; }
  prepareSession(account);
  const view = new WebContentsView({
    webPreferences: {
      partition: accountsLib.partitionFor(account.id),
      contextIsolation: true, nodeIntegration: false, sandbox: true, webviewTag: false,
    },
  });
  guardNavigation(view.webContents, account);
  const svc = serviceOf(account);
  view.webContents.setBackgroundColor('#07101f');
  view.webContents.loadURL(account.id === SURF_ID ? settings.surfUrl : (svc ? svc.webmailUrl : 'about:blank'));
  views.set(account.id, { view, lastUsed: Date.now() });
  return view;
}
function hibernate(accountId) {
  const entry = views.get(accountId);
  if (!entry) return;
  try { win.contentView.removeChildView(entry.view); } catch { /* already removed */ }
  try { entry.view.webContents.close(); } catch { /* gone */ }
  views.delete(accountId);
}
// rects: [{accountId,x,y,width,height}] from renderer pane placeholders, max 3 live (LRU).
function applyLayout(rects) {
  if (!win || win.isDestroyed()) return;
  const wanted = rects.slice(0, layoutLib.MAX_LIVE_VIEWS);
  const keep = wanted.map((r) => r.accountId);
  const oldestFirst = [...views.entries()].sort((a, b) => a[1].lastUsed - b[1].lastUsed).map(([id]) => id);
  for (const id of layoutLib.evictions(oldestFirst, keep)) hibernate(id);
  for (const id of [...views.keys()]) if (!keep.includes(id)) {
    try { win.contentView.removeChildView(views.get(id).view); } catch { /* noop */ }
  }
  for (const rect of wanted) {
    const account = rect.accountId === SURF_ID ? surfAccount : settings.accounts.find((a) => a.id === rect.accountId);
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
  ipcMain.handle('account:delete', async (e, id) => {
    guardSender(e); str(id, 80);
    const account = settings.accounts.find((a) => a.id === id);
    if (!account) throw new Error('account not found');
    hibernate(id);
    settings.accounts = settings.accounts.filter((a) => a.id !== id);
    settings.paneAccountIds = settings.paneAccountIds.filter((x) => x !== id);
    if (!settings.paneAccountIds.length && settings.accounts.length) settings.paneAccountIds = [settings.accounts[0].id];
    delete unreadByAccount[id];
    const ses = session.fromPartition(accountsLib.partitionFor(id)); // wipe its isolated session
    await ses.clearStorageData(); await ses.clearCache();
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
      settings.paneAccountIds = patch.paneAccountIds.filter((id) => ids.has(id));
    }
    if (patch.activePane !== undefined) settings.activePane = Math.min(2, Math.max(0, Number(patch.activePane) || 0));
    if (patch.ratios !== undefined) {
      if (!Array.isArray(patch.ratios) || patch.ratios.length !== 2) throw new Error('bad ratios');
      settings.ratios = patch.ratios.map((r) => layoutLib.clampRatio(r));
    }
    if (patch.expandedServiceIds !== undefined) {
      if (!Array.isArray(patch.expandedServiceIds)) throw new Error('bad expanded');
      settings.expandedServiceIds = patch.expandedServiceIds.filter((x) => typeof x === 'string').slice(0, 200);
    }
    if (patch.darkMode !== undefined) {
      settings.darkMode = patch.darkMode === true;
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
      const raw = str(patch.surfUrl, 2000).trim();
      const url = /^https?:\/\//i.test(raw) ? raw : (/^[\w-]+(\.[\w-]+)+/.test(raw) ? 'https://' + raw : 'https://duckduckgo.com/?q=' + encodeURIComponent(raw));
      settings.surfUrl = url;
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
    const account = accountId === SURF_ID ? surfAccount : settings.accounts.find((a) => a.id === accountId);
    if (!account) throw new Error('account not found');
    if (action === 'external') { const s = serviceOf(account); if (s) shell.openExternal(s.webmailUrl); return true; }
    if (!entry) return false;
    const wc = entry.view.webContents;
    if (action === 'reload') wc.reload();
    else if (action === 'back' && wc.canGoBack()) wc.goBack();
    else if (action === 'forward' && wc.canGoForward()) wc.goForward();
    else if (action === 'home') { const s = serviceOf(account); if (s) wc.loadURL(accountId === SURF_ID ? 'https://www.fedpromptly.com/' : s.webmailUrl); }
    else return false;
    return true;
  });
}

if (!app.requestSingleInstanceLock()) app.quit();
else {
  app.on('second-instance', () => { if (win) { if (win.isMinimized()) win.restore(); win.show(); win.focus(); } });
  app.whenReady().then(() => {
    settings = settingsLib.loadSettings(settingsFile(), accountsLib.defaultAccounts(() => crypto.randomUUID()));
    settingsLib.saveSettings(settingsFile(), settings);
    registerIpc(); createWindow(); setupTray();
    app.on('activate', () => { if (!win) createWindow(); else win.show(); });
  });
  app.on('before-quit', () => { app.isQuitting = true; });
  app.on('window-all-closed', () => { if (process.platform !== 'darwin' && !settings?.minimizeToTray) app.quit(); });
}
