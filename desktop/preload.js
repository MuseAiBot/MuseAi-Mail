'use strict';
const { contextBridge, ipcRenderer } = require('electron');
// Only this narrow mail API crosses into the renderer. No Node, no ipcRenderer itself.
function on(channel, fn) {
  const h = (_e, payload) => fn(payload);
  ipcRenderer.on(channel, h);
  return () => ipcRenderer.removeListener(channel, h);
}
contextBridge.exposeInMainWorld('mail', {
  getState: () => ipcRenderer.invoke('state:get'),
  addAccount: (serviceId) => ipcRenderer.invoke('account:add', serviceId),
  renameAccount: (id, label) => ipcRenderer.invoke('account:rename', id, label),
  deleteAccount: (id) => ipcRenderer.invoke('account:delete', id),
  // value: true/false override, null = follow global dark mode
  setAccountDarkMode: (id, value) => ipcRenderer.invoke('account:setDarkMode', id, value),
  addCustomService: (name, url) => ipcRenderer.invoke('service:addCustom', name, url),
  setUi: (patch) => ipcRenderer.invoke('ui:set', patch),
  setLayout: (rects) => ipcRenderer.invoke('view:layout', rects),
  viewAction: (accountId, action) => ipcRenderer.invoke('view:action', accountId, action),
  clearSurfSession: () => ipcRenderer.invoke('surf:clearSession'),
  checkForUpdate: () => ipcRenderer.invoke('update:check'),
  openExternal: (url) => ipcRenderer.invoke('app:openExternal', url),
  onState: (fn) => on('state:changed', fn),
  onDownload: (fn) => on('download:done', fn),
  onShortcut: (fn) => on('shortcut', fn),
  onPaneError: (fn) => on('pane:error', fn),
});
