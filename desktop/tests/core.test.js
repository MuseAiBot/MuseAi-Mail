'use strict';
const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('fs'); const os = require('os'); const path = require('path');
const catalog = require('../src/lib/catalog');
const accounts = require('../src/lib/accounts');
const settings = require('../src/lib/settings');
const policy = require('../src/lib/policy');
const layout = require('../src/lib/layout');
const unread = require('../src/lib/unread');

const data = JSON.parse(fs.readFileSync(path.join(__dirname, '..', 'src', 'catalog.json'), 'utf8'));
const services = catalog.validateCatalog(data);
const gmail = catalog.byId(services).get('gmail');

test('catalog: 69 services, unique, https, forwarding flagged', () => {
  assert.equal(services.length, 69);
  assert.ok(services.filter((s) => s.forwardingOnly).length >= 6);
  assert.throws(() => catalog.validateCatalog({ services: [{ id: 'x', name: 'X', webmailUrl: 'http://x.test' }] }));
});
test('catalog search + groups', () => {
  assert.ok(catalog.searchServices(services, 'proton').some((s) => s.id === 'proton'));
  assert.equal(catalog.searchServices(services, '').length, 69);
  assert.ok(catalog.groupServices(services).get('forwarding').length >= 6);
});
test('nextLabel GM1 -> GM2, skips renamed HUN/TAT', () => {
  assert.equal(accounts.nextLabel(gmail, []), 'GM1');
  const accs = [{ serviceId: 'gmail', label: 'GM1' }, { serviceId: 'gmail', label: 'HUN' }];
  assert.equal(accounts.nextLabel(gmail, accs), 'GM2');
  assert.equal(accounts.nextLabel(gmail, [...accs, { serviceId: 'gmail', label: 'GM2' }]), 'GM3');
});
test('create/rename/partition/defaults/custom service', () => {
  const a = accounts.createAccount(gmail, [], '12345678-aaaa-bbbb-cccc-dddddddddddd');
  assert.equal(a.label, 'GM1');
  assert.equal(accounts.renameAccount([a], a.id, ' HUN ')[0].label, 'HUN');
  assert.throws(() => accounts.renameAccount([a], a.id, '  '));
  assert.equal(accounts.partitionFor(a.id), `persist:museai-mail:${a.id}`);
  assert.throws(() => accounts.partitionFor('../evil'));
  let i = 0; const defs = accounts.defaultAccounts(() => `uuid-${++i}-xxxx`);
  assert.deepEqual(defs.map((d) => d.label), ['HUN', 'TAT', 'OL1']);
  const custom = accounts.makeCustomService('My Mail', 'https://mail.example.com/', 'abc123');
  assert.equal(custom.id, 'custom-abc123'); assert.equal(custom.initials, 'MM');
  assert.throws(() => accounts.makeCustomService('X', 'http://mail.example.com/', 'y'));
});
test('settings normalize + atomic save/load roundtrip', () => {
  const dir = fs.mkdtempSync(path.join(os.tmpdir(), 'museai-mail-'));
  const file = path.join(dir, 'settings.json');
  const s = settings.defaultSettings(accounts.defaultAccounts(() => Math.random().toString(36).slice(2) + '-uuid-xxxx'));
  settings.saveSettings(file, s);
  assert.deepEqual(settings.loadSettings(file, []).accounts.map((a) => a.label), ['HUN', 'TAT', 'OL1']);
  assert.equal(fs.readdirSync(dir).filter((f) => f.includes('.tmp')).length, 0);
  const bad = settings.normalizeSettings({ mode: 'nope', paneAccountIds: ['ghost'], ratios: [9, -1] }, s.accounts);
  assert.equal(bad.mode, 'single'); assert.ok(bad.paneAccountIds.length >= 1); assert.deepEqual(bad.ratios, [0.5, 0.5]);
});
test('policy: own hosts + auth allowed, others external, permissions', () => {
  assert.ok(policy.isAllowedNavigation('https://mail.google.com/mail/u/0/', gmail));
  assert.ok(policy.isAllowedNavigation('https://accounts.google.com/signin', gmail));
  assert.ok(!policy.isAllowedNavigation('https://evil.example.com/', gmail));
  assert.ok(!policy.isAllowedNavigation('http://mail.google.com/', gmail));
  assert.ok(!policy.isAllowedNavigation('file:///etc/passwd', gmail));
  assert.ok(policy.permissionDecision('notifications', 'https://mail.google.com/', gmail));
  assert.ok(!policy.permissionDecision('media', 'https://mail.google.com/', gmail));
  assert.ok(!policy.permissionDecision('notifications', 'https://evil.example.com/', gmail));
});
test('policy: unique download names', () => {
  const dir = path.join(path.parse(__dirname).root, 'dl');
  const existing = new Set([path.join(dir, 'report.pdf'), path.join(dir, 'report (1).pdf')]);
  assert.equal(policy.uniqueDownloadName(dir, 'report.pdf', (p) => existing.has(p)), 'report (2).pdf');
  assert.equal(policy.uniqueDownloadName('/dl', '../../etc/passwd', () => false), 'passwd');
});
test('layout panes + LRU evictions cap 3', () => {
  const panes = layout.computePanes('split2', { x: 260, y: 100, width: 800, height: 600 }, [0.5, 0.5]);
  assert.equal(panes.length, 2); assert.equal(panes[0].height + panes[1].height, 600); assert.equal(panes[1].y, 400);
  assert.equal(layout.computePanes('stack', { x: 0, y: 0, width: 10, height: 10 }, []).length, 0);
  assert.equal(layout.computePanes('split3', { x: 0, y: 0, width: 10, height: 90 }, [1, 1, 1]).length, 3);
  assert.deepEqual(layout.evictions(['a', 'b', 'c', 'd'], ['c', 'd']), ['a']);
  assert.deepEqual(layout.evictions(['a', 'b'], ['a', 'b']), []);
  assert.equal(layout.clampRatio(2), 0.85);
});
test('unread title parsing', () => {
  assert.equal(unread.parseUnread('(3) Inbox - Gmail'), 3);
  assert.equal(unread.parseUnread('Inbox (12) - Yahoo Mail'), 12);
  assert.equal(unread.parseUnread('Gmail'), 0);
  assert.equal(unread.totalUnread({ a: 2, b: 3 }), 5);
});
