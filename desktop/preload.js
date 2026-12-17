'use strict';
const { contextBridge, ipcRenderer } = require('electron');
// Only this narrow mail API crosses into the renderer. No Node, no ipcRenderer itself.
contextBridge.exposeInMainWorld('mail', {
  getState: () => ipcRenderer.invoke('state:get'),
  addAccount: (serviceId) => ipcRenderer.invoke('account:add', serviceId),
  renameAccount: (id, label) => ipcRenderer.invoke('account:rename', id, label),
  deleteAccount: (id) => ipcRenderer.invoke('account:delete', id),
  addCustomService: (name, url) => ipcRenderer.invoke('service:addCustom', name, url),
  setUi: (patch) => ipcRenderer.invoke('ui:set', patch),
  setLayout: (rects) => ipcRenderer.invoke('view:layout', rects),
  viewAction: (accountId, action) => ipcRenderer.invoke('view:action', accountId, action),
  onState: (fn) => { const h = (_e, s) => fn(s); ipcRenderer.on('state:changed', h); return () => ipcRenderer.removeListener('state:changed', h); },
});
