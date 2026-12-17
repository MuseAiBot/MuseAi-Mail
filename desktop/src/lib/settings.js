'use strict';
const fs = require('fs');
const path = require('path');
const MODES = ['single', 'split2', 'split3', 'stack', 'surf'];
const THEMES = ['blue', 'violet', 'teal', 'sunset'];
function defaultSettings(accounts) {
  return {
    version: 1, accounts: accounts || [], customServices: [], mode: 'single',
    paneAccountIds: (accounts || []).slice(0, 3).map((a) => a.id),
    activePane: 0, ratios: [0.5, 0.5], expandedServiceIds: ['gmail', 'outlook'],
    minimizeToTray: true, darkMode: true, theme: 'blue', mailList: 'human', surfUrl: 'https://www.fedpromptly.com/', darkMode: true, theme: 'blue', surfUrl: 'https://www.fedpromptly.com/',
  };
}
function normalizeSettings(raw, fallbackAccounts) {
  const d = defaultSettings(fallbackAccounts);
  if (!raw || typeof raw !== 'object') return d;
  const accounts = Array.isArray(raw.accounts) && raw.accounts.length
    ? raw.accounts.filter((a) => a && a.id && a.serviceId && a.label) : d.accounts;
  const ids = new Set(accounts.map((a) => a.id));
  let panes = Array.isArray(raw.paneAccountIds) ? raw.paneAccountIds.filter((id) => ids.has(id)) : [];
  if (!panes.length) panes = accounts.slice(0, 3).map((a) => a.id);
  const ratios = Array.isArray(raw.ratios) && raw.ratios.length === 2
    && raw.ratios.every((r) => Number.isFinite(r) && r > 0.1 && r < 0.9) ? raw.ratios : d.ratios;
  return {
    version: 1, accounts,
    customServices: Array.isArray(raw.customServices) ? raw.customServices.filter((s) => s && s.id && s.webmailUrl) : [],
    mode: MODES.includes(raw.mode) ? raw.mode : 'single',
    paneAccountIds: panes.slice(0, 3),
    activePane: Number.isInteger(raw.activePane) ? Math.min(Math.max(raw.activePane, 0), 2) : 0,
    ratios,
    expandedServiceIds: Array.isArray(raw.expandedServiceIds) ? raw.expandedServiceIds.filter((x) => typeof x === 'string') : d.expandedServiceIds,
    minimizeToTray: raw.minimizeToTray !== false,
    darkMode: raw.darkMode !== false,
    theme: THEMES.includes(raw.theme) ? raw.theme : 'blue',
    mailList: raw.mailList === 'botted' ? 'botted' : 'human',
    surfUrl: typeof raw.surfUrl === 'string' && /^https:\/\//.test(raw.surfUrl) ? raw.surfUrl : d.surfUrl,
    darkMode: raw.darkMode !== false,
    theme: THEMES.includes(raw.theme) ? raw.theme : 'blue',
    surfUrl: typeof raw.surfUrl === 'string' && /^https:\/\//.test(raw.surfUrl) ? raw.surfUrl : d.surfUrl,
  };
}
function loadSettings(file, fallbackAccounts) {
  try { return normalizeSettings(JSON.parse(fs.readFileSync(file, 'utf8')), fallbackAccounts); }
  catch { return defaultSettings(fallbackAccounts); }
}
// Atomic: write temp in same dir, fsync, rename over target.
function saveSettings(file, settings) {
  fs.mkdirSync(path.dirname(file), { recursive: true });
  const tmp = `${file}.tmp-${process.pid}`;
  const fd = fs.openSync(tmp, 'w');
  try { fs.writeSync(fd, JSON.stringify(settings, null, 2)); fs.fsyncSync(fd); } finally { fs.closeSync(fd); }
  fs.renameSync(tmp, file);
}
module.exports = { MODES, THEMES, THEMES, defaultSettings, normalizeSettings, loadSettings, saveSettings };
