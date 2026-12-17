'use strict';
const path = require('path');
// Auth / SSO hosts a webmail login legitimately bounces through.
const AUTH_HOSTS = [
  'accounts.google.com', 'login.live.com', 'login.microsoftonline.com', 'login.yahoo.com',
  'appleid.apple.com', 'idmsa.apple.com', 'account.proton.me', 'login.aol.com',
  'passport.yandex.com', 'oauth.yandex.com', 'nid.naver.com', 'accounts.kakao.com',
  'ptlogin2.qq.com', 'ssl.ptlogin2.qq.com', 'reg.163.com', 'dl.reg.163.com',
  'auth.zoho.com', 'accounts.zoho.com', 'login.orange.fr', 'id.orange.fr',
];
function hostMatches(host, domain) { return host === domain || host.endsWith(`.${domain}`); }
function serviceHosts(service) {
  const hosts = new Set();
  for (const u of [service && service.webmailUrl, service && service.loginUrl]) {
    try { if (u) hosts.add(new URL(u).hostname); } catch { /* ignore */ }
  }
  for (const d of (service && service.domains) || []) hosts.add(d);
  return [...hosts];
}
// Allowed in-view: https on the service's own hosts/domains or a known auth host.
// Everything else (other sites, http, file:, etc.) goes to the system browser / is blocked.
function isAllowedNavigation(url, service) {
  let u; try { u = new URL(url); } catch { return false; }
  if (u.protocol === 'about:' && u.href === 'about:blank') return true;
  if (u.protocol !== 'https:') return false;
  if (AUTH_HOSTS.some((h) => hostMatches(u.hostname, h))) return true;
  return serviceHosts(service).some((h) => hostMatches(u.hostname, h) || hostMatches(h, u.hostname));
}
function permissionDecision(permission, requestingUrl, service) {
  if (permission !== 'notifications') return false;
  return isAllowedNavigation(requestingUrl, service);
}
function uniqueDownloadName(dir, filename, existsFn) {
  const safe = path.basename(String(filename || 'download')).replace(/[<>:"/\\|?*\x00-\x1f]/g, '_') || 'download';
  const ext = path.extname(safe); const stem = ext ? safe.slice(0, -ext.length) : safe;
  let candidate = safe;
  for (let n = 1; existsFn(path.join(dir, candidate)); n++) candidate = `${stem} (${n})${ext}`;
  return candidate;
}
module.exports = { AUTH_HOSTS, hostMatches, serviceHosts, isAllowedNavigation, permissionDecision, uniqueDownloadName };
