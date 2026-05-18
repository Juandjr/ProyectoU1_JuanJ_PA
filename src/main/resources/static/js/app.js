const apiBase = '/api';
const sections = ['characters', 'roles', 'skills'];

function showAlert(message, type='info'){
  const alerts = document.getElementById('alerts');
  const el = document.createElement('div');
  el.className = `alert alert-${type} alert-area`;
  el.textContent = message;
  alerts.appendChild(el);
  setTimeout(()=> el.remove(), 3500);
}

function showSection(name){
  sections.forEach(section => {
    const panel = document.getElementById(`panel-${section}`);
    const button = document.querySelector(`[data-section="${section}"]`);
    if(panel) panel.classList.toggle('d-none', section !== name);
    if(button) button.classList.toggle('active', section === name);
  });
  const titleMap = { characters: 'Personajes', roles: 'Roles', skills: 'Habilidades' };
  const title = document.getElementById('activeSectionTitle');
  if(title) title.textContent = titleMap[name] || '';
}

function attachSectionNavigation(){
  document.querySelectorAll('.sidebar-nav [data-section]').forEach(btn => {
    btn.addEventListener('click', () => {
      const section = btn.dataset.section;
      showSection(section);
      if(section === 'characters') loadCharacters();
      if(section === 'roles') loadRoles();
      if(section === 'skills') loadSkills();
    });
  });
}

async function fetchJson(path, opts){
  const res = await fetch(path, opts);
  if(!res.ok) throw new Error(await res.text());
  return res.json();
}

async function loadCharacters(){
  try{
    const data = await fetchJson(`${apiBase}/characters`);
    renderCharacters(data);
  }catch(e){ showAlert('Error cargando characters','danger'); }
}

async function loadRoles(){
  try{
    const data = await fetchJson(`${apiBase}/roles`);
    renderRoles(data);
  }catch(e){ showAlert('Error cargando roles','danger'); }
}

async function loadSkills(){
  try{
    const data = await fetchJson(`${apiBase}/skills`);
    renderSkills(data);
  }catch(e){ showAlert('Error cargando skills','danger'); }
}

function renderCharacters(list){
  const container = document.getElementById('charactersList');
  if(!list.length){ container.innerHTML = '<p class="text-muted">No hay personajes.</p>'; return; }
  const rows = list.map(c=>`<tr data-id="${c.id}"><td>${c.id}</td><td>${c.nickname||c.name||''}</td><td>${c.level||''}</td><td>${c.experience||0}</td><td><div class="btn-group btn-group-sm" role="group"><button class="btn btn-outline-primary btn-view" data-id="${c.id}">Ver</button><button class="btn btn-outline-secondary btn-edit" data-id="${c.id}">Editar</button><button class="btn btn-outline-danger btn-delete" data-id="${c.id}">Borrar</button></div></td></tr>`).join('');
  container.innerHTML = `<table class="table table-sm"><thead><tr><th>ID</th><th>Nombre</th><th>Lvl</th><th>XP</th><th>Acciones</th></tr></thead><tbody>${rows}</tbody></table>`;
  document.querySelectorAll('#charactersList tbody tr').forEach(r=> r.addEventListener('click', ()=> selectRow(r)));
  document.querySelectorAll('.btn-view').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); viewCharacter(b.dataset.id); }));
  document.querySelectorAll('.btn-edit').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); editCharacter(b.dataset.id); }));
  document.querySelectorAll('.btn-delete').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); deleteCharacter(b.dataset.id); }));
}

function renderRoles(list){
  const container = document.getElementById('rolesList');
  if(!list.length){ container.innerHTML = '<p class="text-muted">No hay roles.</p>'; return; }
  const rows = list.map(r=>`<tr><td>${r.id}</td><td>${r.name}</td><td><div class="btn-group btn-group-sm" role="group"><button class="btn btn-outline-primary btn-view-role" data-id="${r.id}">Ver</button><button class="btn btn-outline-secondary btn-edit-role" data-id="${r.id}">Editar</button><button class="btn btn-outline-danger btn-delete-role" data-id="${r.id}">Borrar</button></div></td></tr>`).join('');
  container.innerHTML = `<table class="table table-sm"><thead><tr><th>ID</th><th>Nombre</th><th>Acciones</th></tr></thead><tbody>${rows}</tbody></table>`;
  document.querySelectorAll('.btn-view-role').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); viewRole(b.dataset.id); }));
  document.querySelectorAll('.btn-edit-role').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); editRole(b.dataset.id); }));
  document.querySelectorAll('.btn-delete-role').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); deleteRole(b.dataset.id); }));
}

function renderSkills(list){
  const container = document.getElementById('skillsList');
  if(!list.length){ container.innerHTML = '<p class="text-muted">No hay skills.</p>'; return; }
  const rows = list.map(s=>`<tr><td>${s.id}</td><td>${s.name}</td><td><div class="btn-group btn-group-sm" role="group"><button class="btn btn-outline-primary btn-view-skill" data-id="${s.id}">Ver</button><button class="btn btn-outline-secondary btn-edit-skill" data-id="${s.id}">Editar</button><button class="btn btn-outline-danger btn-delete-skill" data-id="${s.id}">Borrar</button></div></td></tr>`).join('');
  container.innerHTML = `<table class="table table-sm"><thead><tr><th>ID</th><th>Nombre</th><th>Acciones</th></tr></thead><tbody>${rows}</tbody></table>`;
  document.querySelectorAll('.btn-view-skill').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); viewSkill(b.dataset.id); }));
  document.querySelectorAll('.btn-edit-skill').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); editSkill(b.dataset.id); }));
  document.querySelectorAll('.btn-delete-skill').forEach(b=> b.addEventListener('click', e=>{ e.stopPropagation(); deleteSkill(b.dataset.id); }));
}

let selectedCharacterId = null;
function selectRow(row){
  document.querySelectorAll('#charactersList tbody tr').forEach(r=> r.classList.remove('selected-row'));
  row.classList.add('selected-row');
  selectedCharacterId = row.dataset.id;
}

document.querySelectorAll('#refreshAll, .refresh-all').forEach(btn => {
  btn.addEventListener('click', ()=>{ loadAll(); showAlert('Refrescado','info'); });
});

// Character actions
async function viewCharacter(id){
  try{
    const c = await fetchJson(`${apiBase}/characters/${id}`);
    const pane = document.getElementById('characterDetails');
    const role = c.clase || c.role || null;
    const guild = c.guild || null;
    const skills = c.skills || [];
    pane.innerHTML = `<div class="card"><div class="card-body"><h6>Detalle #${c.id}</h6><p><strong>Nombre:</strong> ${c.nickname||c.name||''}</p><p><strong>Descripción:</strong> ${c.description||''}</p><p><strong>Lvl:</strong> ${c.level||''} <strong>XP:</strong> ${c.experience||0}</p><p><strong>HP:</strong> ${c.hp||''} <strong>Mana:</strong> ${c.mana||''}</p><p><strong>Ataque:</strong> ${c.attack||''} <strong>Defensa:</strong> ${c.defense||''}</p>` +
      (role?`<p><strong>Role:</strong> ${role.name||role.nombre||''} (ID: ${role.id}) - HP base: ${role.hpBase||role.hp_base||''}, Mana base: ${role.manaBase||''}</p>`:'') +
      (guild?`<p><strong>Guild:</strong> ${guild.name||guild.nombre||''} (ID: ${guild.id})</p>`:'') +
      (skills.length?`<p><strong>Skills:</strong> ${skills.map(s=>s.name||s.nombre||s.id).join(', ')}</p>`:'') +
      `</div></div>`;
  }catch(e){ showAlert('Error cargando detalle','danger'); }
}

function populateCharacterForm(c){
  const form = document.getElementById('createCharacterForm');
  form.id.value = c.id;
  form.name.value = c.nickname||c.name||'';
  form.description.value = c.description||'';
  const role = c.clase || c.role || null;
  form.roleId.value = role ? role.id : '';
  form.skillIds.value = c.skills ? c.skills.map(s=>s.id).join(',') : '';
  form.level.value = c.level || '';
  form.experience.value = c.experience || '';
  form.hp.value = c.hp || '';
  form.mana.value = c.mana || '';
  form.attack.value = c.attack || '';
  form.defense.value = c.defense || '';
  form.guildId.value = c.guild ? c.guild.id : '';
  document.getElementById('characterSubmitBtn').textContent = 'Guardar';
  document.getElementById('cancelCharacterEdit').classList.remove('d-none');
}

async function editCharacter(id){
  try{
    const c = await fetchJson(`${apiBase}/characters/${id}`);
    populateCharacterForm(c);
  }catch(e){ showAlert('Error cargando para editar','danger'); }
}

async function deleteCharacter(id){
  if(!confirm('Borrar personaje #' + id + '?')) return;
  try{
    const res = await fetch(`${apiBase}/characters/${id}`, { method:'DELETE' });
    if(!res.ok) throw new Error('Error');
    showAlert('Personaje borrado','success'); loadCharacters();
  }catch(e){ showAlert('Error borrando personaje','danger'); }
}

document.getElementById('cancelCharacterEdit').addEventListener('click', ()=>{
  const form = document.getElementById('createCharacterForm'); form.reset(); form.id.value = ''; document.getElementById('characterSubmitBtn').textContent = 'Crear'; document.getElementById('cancelCharacterEdit').classList.add('d-none'); document.getElementById('characterDetails').innerHTML='';
});

document.getElementById('createRoleForm').addEventListener('submit', async e=>{
  e.preventDefault();
  const form = e.target;
  const id = form.id.value;
  const name = form.name.value.trim();
  if(!name) return;
  try{
    if(id){
      const payload = { name, description: form.description ? form.description.value : undefined, baseHealth: form.baseHealth.value ? Number(form.baseHealth.value) : undefined, baseMana: form.baseMana.value ? Number(form.baseMana.value) : undefined, baseAttack: form.baseAttack.value ? Number(form.baseAttack.value) : undefined, baseDefense: form.baseDefense.value ? Number(form.baseDefense.value) : undefined };
      await fetchJson(`${apiBase}/roles/${id}`, { method:'PUT', headers:{'Content-Type':'application/json'}, body:JSON.stringify(payload) });
      showAlert('Role actualizado','success');
    } else {
      const payload = { name, description: form.description ? form.description.value : undefined, baseHealth: form.baseHealth.value ? Number(form.baseHealth.value) : undefined, baseMana: form.baseMana.value ? Number(form.baseMana.value) : undefined, baseAttack: form.baseAttack.value ? Number(form.baseAttack.value) : undefined, baseDefense: form.baseDefense.value ? Number(form.baseDefense.value) : undefined };
      await fetchJson(`${apiBase}/roles`, { method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify(payload) });
      showAlert('Role creado','success');
    }
    loadRoles(); form.reset(); form.id.value=''; document.getElementById('roleSubmitBtn').textContent='Crear'; document.getElementById('cancelRoleEdit').classList.add('d-none');
  }catch(err){ showAlert('Error creando/actualizando role','danger'); }
});

async function viewRole(id){
  try{
    const r = await fetchJson(`${apiBase}/roles/${id}`);
    const allSkills = await fetchJson(`${apiBase}/skills`);
    const related = allSkills.filter(s=> s.clase && (s.clase.id == r.id || s.clase == r.id));
    document.getElementById('roleDetails').innerHTML = `<div class="card"><div class="card-body"><h6>Role #${r.id}</h6><p><strong>Nombre:</strong> ${r.name}</p><p><strong>Descripción:</strong> ${r.description||'<span class="text-muted">No disponible</span>'}</p><p><strong>HP base:</strong> ${r.hpBase||r.hp_base||0} <strong>Mana base:</strong> ${r.manaBase||0}</p><p><strong>Ataque base:</strong> ${r.attackBase||0} <strong>Defensa base:</strong> ${r.defenseBase||0}</p><p><strong>Creado:</strong> ${r.createdAt||r.created_at||'<span class="text-muted">No disponible</span>'}</p><p><strong>Skills relacionados:</strong> ${related.length ? related.map(s=>s.name||s.nombre).join(', ') : '<span class="text-muted">Ninguna</span>'}</p></div></div>`;
  }catch(e){ showAlert('Error cargando role','danger'); }
}

async function editRole(id){ try{ const r = await fetchJson(`${apiBase}/roles/${id}`); const form = document.getElementById('createRoleForm'); form.id.value = r.id; form.name.value = r.name; form.description.value = r.description || ''; form.baseHealth.value = r.hpBase || r.hp_base || ''; form.baseMana.value = r.manaBase || ''; form.baseAttack.value = r.attackBase || ''; form.baseDefense.value = r.defenseBase || ''; document.getElementById('roleSubmitBtn').textContent='Guardar'; document.getElementById('cancelRoleEdit').classList.remove('d-none'); }catch(e){ showAlert('Error cargando role','danger'); } }

async function deleteRole(id){ if(!confirm('Borrar role #' + id + '?')) return; try{ const res = await fetch(`${apiBase}/roles/${id}`, { method:'DELETE' }); if(!res.ok) throw new Error('err'); showAlert('Role borrado','success'); loadRoles(); }catch(e){ showAlert('Error borrando role','danger'); } }

document.getElementById('cancelRoleEdit').addEventListener('click', ()=>{ const form=document.getElementById('createRoleForm'); form.reset(); form.id.value=''; document.getElementById('roleSubmitBtn').textContent='Crear'; document.getElementById('cancelRoleEdit').classList.add('d-none'); document.getElementById('roleDetails').innerHTML=''; });

document.getElementById('createSkillForm').addEventListener('submit', async e=>{
  e.preventDefault();
  const form = e.target;
  const id = form.id.value;
  const name = form.name.value.trim();
  if(!name) return;
  try{
    if(id){
      const payload = { name, description: form.description ? form.description.value : undefined, dmg: form.dmg.value ? Number(form.dmg.value) : undefined, costoMana: form.costoMana.value ? Number(form.costoMana.value) : undefined, cooldown: form.cooldown.value ? Number(form.cooldown.value) : undefined, lvlDesbloqueo: form.lvlDesbloqueo.value ? Number(form.lvlDesbloqueo.value) : undefined, typeId: form.typeId.value ? Number(form.typeId.value) : undefined, rarityId: form.rarityId.value ? Number(form.rarityId.value) : undefined, roleId: form.roleId.value ? Number(form.roleId.value) : undefined };
      await fetchJson(`${apiBase}/skills/${id}`, { method:'PUT', headers:{'Content-Type':'application/json'}, body:JSON.stringify(payload) });
      showAlert('Skill actualizado','success');
    } else {
      const payload = { name, description: form.description ? form.description.value : undefined, dmg: form.dmg.value ? Number(form.dmg.value) : undefined, costoMana: form.costoMana.value ? Number(form.costoMana.value) : undefined, cooldown: form.cooldown.value ? Number(form.cooldown.value) : undefined, lvlDesbloqueo: form.lvlDesbloqueo.value ? Number(form.lvlDesbloqueo.value) : undefined, typeId: form.typeId.value ? Number(form.typeId.value) : undefined, rarityId: form.rarityId.value ? Number(form.rarityId.value) : undefined, roleId: form.roleId.value ? Number(form.roleId.value) : undefined };
      await fetchJson(`${apiBase}/skills`, { method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify(payload) });
      showAlert('Skill creado','success');
    }
    loadSkills(); form.reset(); form.id.value=''; document.getElementById('skillSubmitBtn').textContent='Crear'; document.getElementById('cancelSkillEdit').classList.add('d-none');
  }catch(err){ showAlert('Error creando/actualizando skill','danger'); }
});

async function viewSkill(id){ try{ const s = await fetchJson(`${apiBase}/skills/${id}`); document.getElementById('skillDetails').innerHTML = `<div class="card"><div class="card-body"><h6>Skill #${s.id}</h6><p><strong>Nombre:</strong> ${s.name}</p><p><strong>Descripción:</strong> ${s.description||'<span class="text-muted">No disponible</span>'}</p><p><strong>Dmg:</strong> ${s.dmg||0} <strong>ManaCost:</strong> ${s.manaCost||s.costo_mana||0} <strong>Cooldown:</strong> ${s.cooldown||0}</p><p><strong>Req Lvl:</strong> ${s.requiredLevel||s.lvl_desbloqueo||0}</p><p><strong>Tipo:</strong> ${s.tipo? s.tipo.name : '<span class="text-muted">No disponible</span>'} <strong>Rareza:</strong> ${s.rareza? s.rareza.name : '<span class="text-muted">No disponible</span>'} <strong>Role:</strong> ${s.clase? s.clase.name : '<span class="text-muted">No disponible</span>'}</p><p><strong>Creado:</strong> ${s.createdAt||s.created_at||'<span class="text-muted">No disponible</span>'} <strong>Actualizado:</strong> ${s.updatedAt||s.updated_at||'<span class="text-muted">No disponible</span>'}</p></div></div>`; }catch(e){ showAlert('Error cargando skill','danger'); } }

async function editSkill(id){ try{ const s = await fetchJson(`${apiBase}/skills/${id}`); const form = document.getElementById('createSkillForm'); form.id.value = s.id; form.name.value = s.name; form.description.value = s.description || ''; form.dmg.value = s.dmg || ''; form.costoMana.value = s.manaCost || ''; form.cooldown.value = s.cooldown || ''; form.lvlDesbloqueo.value = s.requiredLevel || ''; form.typeId.value = s.tipo ? s.tipo.id : ''; form.rarityId.value = s.rareza ? s.rareza.id : ''; form.roleId.value = s.clase ? s.clase.id : ''; document.getElementById('skillSubmitBtn').textContent='Guardar'; document.getElementById('cancelSkillEdit').classList.remove('d-none'); }catch(e){ showAlert('Error cargando skill','danger'); } }

async function deleteSkill(id){ if(!confirm('Borrar skill #' + id + '?')) return; try{ const res = await fetch(`${apiBase}/skills/${id}`, { method:'DELETE' }); if(!res.ok) throw new Error('err'); showAlert('Skill borrado','success'); loadSkills(); }catch(e){ showAlert('Error borrando skill','danger'); } }

document.getElementById('cancelSkillEdit').addEventListener('click', ()=>{ const form=document.getElementById('createSkillForm'); form.reset(); form.id.value=''; document.getElementById('skillSubmitBtn').textContent='Crear'; document.getElementById('cancelSkillEdit').classList.add('d-none'); document.getElementById('skillDetails').innerHTML=''; });

document.getElementById('createCharacterForm').addEventListener('submit', async e=>{
  e.preventDefault();
  const form = e.target;
  const id = form.id.value;
  const payload = {
    name: form.name.value.trim(),
    description: form.description.value.trim() || undefined,
    roleId: form.roleId.value ? Number(form.roleId.value) : undefined,
    guildId: form.guildId.value ? Number(form.guildId.value) : undefined,
    skillIds: form.skillIds.value ? form.skillIds.value.split(',').map(s=>Number(s.trim())).filter(Boolean) : undefined,
    level: form.level.value ? Number(form.level.value) : undefined,
    experience: form.experience.value ? Number(form.experience.value) : undefined,
    hp: form.hp.value ? Number(form.hp.value) : undefined,
    mana: form.mana.value ? Number(form.mana.value) : undefined,
    attack: form.attack.value ? Number(form.attack.value) : undefined,
    defense: form.defense.value ? Number(form.defense.value) : undefined
  };
  try{
    if(id){
      await fetchJson(`${apiBase}/characters/${id}`, { method:'PUT', headers:{'Content-Type':'application/json'}, body:JSON.stringify(payload) });
      showAlert('Personaje actualizado','success');
    } else {
      await fetchJson(`${apiBase}/characters`, { method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify(payload) });
      showAlert('Personaje creado','success');
    }
    loadCharacters(); form.reset(); form.id.value=''; document.getElementById('characterSubmitBtn').textContent='Crear'; document.getElementById('cancelCharacterEdit').classList.add('d-none');
  }catch(err){ showAlert('Error creando/actualizando personaje','danger'); }
});

const addExperienceButton = document.getElementById('addExperienceBtn');
if(addExperienceButton){
  addExperienceButton.addEventListener('click', async ()=>{
    if(!selectedCharacterId){ showAlert('Selecciona un personaje primero','warning'); return; }
    try{
      const res = await fetchJson(`${apiBase}/characters/${selectedCharacterId}/experience`, { method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({amount:100}) });
      showAlert('Experiencia añadida','success'); loadCharacters();
    }catch(e){ showAlert('Error al añadir XP','danger'); }
  });
}

async function loadAll(){ await Promise.all([loadCharacters(), loadRoles(), loadSkills()]); }

window.addEventListener('load', ()=>{
  attachSectionNavigation();
  showSection('characters');
  loadAll();
});
