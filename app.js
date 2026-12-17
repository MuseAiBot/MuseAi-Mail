"use strict";
/* MuseAi-Mail GitHub Pages demo: mock webview frame only.
   No real login, no real mail, no IMAP/OAuth. */
const SERVICES = [
  { id: "gmail", name: "Gmail", initials: "GM", color: "#ea4335", url: "mail.google.com" },
  { id: "outlook", name: "Outlook", initials: "OL", color: "#0078d4", url: "outlook.live.com" },
  { id: "yahoo", name: "Yahoo", initials: "YH", color: "#6001d2", url: "mail.yahoo.com" },
  { id: "icloud", name: "iCloud", initials: "iC", color: "#5aaaff", url: "www.icloud.com/mail" },
  { id: "proton", name: "Proton", initials: "PR", color: "#6d4aff", url: "mail.proton.me" },
  { id: "tuta", name: "Tuta", initials: "TU", color: "#840000", url: "app.tuta.com" },
  { id: "fastmail", name: "Fastmail", initials: "FM", color: "#005ac8", url: "app.fastmail.com" },
  { id: "zoho", name: "Zoho", initials: "ZO", color: "#e24136", url: "mail.zoho.com" },
  { id: "gmx", name: "GMX", initials: "GX", color: "#008cc8", url: "www.gmx.com" },
  { id: "mailcom", name: "Mail.com", initials: "MC", color: "#00a078", url: "www.mail.com" },
  { id: "yandex", name: "Yandex", initials: "YX", color: "#fc3f1d", url: "mail.yandex.com" },
  { id: "mailinator", name: "Mailinator", initials: "MN", color: "#f59e0b", url: "www.mailinator.com" },
  { id: "aol", name: "AOL", initials: "AO", color: "#00aa5a", url: "mail.aol.com" }
];
const MOCK = [
  ["Welcome to your inbox", "Mock message — no real mail here"],
  ["Your receipt is ready", "Mock message — labels only, HUN / TAT"],
  ["Weekly digest", "Mock message — isolated session"],
  ["Security check complete", "Mock message — signed in on the provider page"]
];
let accounts = [
  { service: "gmail", label: "HUN" },
  { service: "gmail", label: "TAT" },
  { service: "outlook", label: "OL1" },
  { service: "proton", label: "PR1" }
];
let view = "split2";
let active = 0;
const $ = (s) => document.querySelector(s);
const esc = (s) => String(s).replace(/[&<>"']/g, (c) => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[c]));
const svc = (id) => SERVICES.find((s) => s.id === id) || SERVICES[0];

function paneHTML(acct, idx) {
  const s = svc(acct.service);
  const msgs = MOCK.map((m) =>
    `<div class="msg"><span class="dot" style="background:${s.color}"></span><div><strong>${m[0]}</strong><small>${m[1]}</small></div></div>`).join("");
  return `<section class="pane" data-pane="${idx}">
    <header><span class="badge" style="background:${s.color}">${s.initials}</span>
      <div class="ptitle"><strong>${esc(s.name)}&nbsp;&nbsp;${esc(acct.label)}</strong><small>${s.url}</small></div>
      <span class="mock">MOCK WEBVIEW</span>
      <button class="pencil" data-rename="${idx}" aria-label="Rename ${esc(acct.label)}" title="Rename">✎</button></header>
    <div class="msgs">${msgs}</div></section>`;
}

function renderPanes() {
  const host = $("#panes");
  let list = accounts;
  if (view === "single") list = [accounts[active]];
  if (view === "split2") list = accounts.slice(0, 2);
  if (view === "split3") list = accounts.slice(0, 3);
  host.className = "panes view-" + view;
  host.innerHTML = list.map((a) => paneHTML(a, accounts.indexOf(a))).join("");
  document.querySelectorAll("[data-view]").forEach((b) =>
    b.classList.toggle("on", b.dataset.view === view));
}

function renderRail() {
  $("#railList").innerHTML = SERVICES.map((s) => {
    const subs = accounts.map((a, i) => ({ a, i })).filter(({ a }) => a.service === s.id);
    const subHTML = subs.map(({ a, i }) =>
      `<div class="sub ${i === active ? "on" : ""}">
         <button class="subname" data-open="${i}">${esc(a.label)}</button>
         <button class="pencil" data-rename="${i}" aria-label="Rename ${esc(a.label)}" title="Rename">✎</button>
       </div>`).join("");
    const plus = subs.length
      ? `<button class="add" data-add="${s.id}">+ ADD ${s.initials}${subs.length + 1}</button>` : "";
    return `<div class="svc"><button class="svchead" data-svc="${s.id}">
      <span class="badge" style="background:${s.color}">${s.initials}</span>${s.name}</button>
      ${subHTML}${plus}</div>`;
  }).join("");
}

function render() { renderRail(); renderPanes(); }

function rename(i) {
  const next = window.prompt("Rename sub-account", accounts[i].label);
  if (next && next.trim()) { accounts[i].label = next.trim().slice(0, 12); render(); }
}

document.addEventListener("click", (e) => {
  const v = e.target.closest("[data-view]");
  if (v) { view = v.dataset.view; renderPanes(); return; }
  const r = e.target.closest("[data-rename]");
  if (r) { rename(Number(r.dataset.rename)); return; }
  const add = e.target.closest("[data-add]");
  if (add) {
    const s = svc(add.dataset.add);
    const n = accounts.filter((a) => a.service === s.id).length + 1;
    accounts.push({ service: s.id, label: s.initials + n });
    active = accounts.length - 1; render(); return;
  }
  const open = e.target.closest("[data-open]");
  if (open) { active = Number(open.dataset.open); if (view === "single") renderPanes(); renderRail(); return; }
  const head = e.target.closest("[data-svc]");
  if (head) {
    const id = head.dataset.svc;
    if (!accounts.some((a) => a.service === id)) {
      accounts.push({ service: id, label: svc(id).initials + "1" });
    }
    active = accounts.findIndex((a) => a.service === id);
    render();
  }
});

document.addEventListener("DOMContentLoaded", render);
