// ========== STORAGE ==========
let events = JSON.parse(localStorage.getItem("events")) || [];
let participants = JSON.parse(localStorage.getItem("participants")) || [];

function saveData() {
  localStorage.setItem("events", JSON.stringify(events));
  localStorage.setItem("participants", JSON.stringify(participants));
}

// ========== ADD EVENT ==========
function addEvent() {
  const id = Number(eventId.value);
  const name = eventName.value.trim();
  const date = eventDate.value;
  const cap = Number(eventCap.value);

  if (!id || !name || !date || !cap) return alert("Fill all fields");
  if (events.some(e => e.id === id)) return alert("Event ID exists");

  events.push({ id, name, date, cap, registered: [] });
  saveData();
  alert("Event added");
}

// ========== ADD PARTICIPANT ==========
function addParticipant() {
  const id = Number(partId.value);
  const name = partName.value.trim();
  const email = partEmail.value.trim();

  if (!id || !name || !email) return alert("Fill all fields");
  if (participants.some(p => p.id === id)) return alert("Participant ID exists");

  participants.push({ id, name, email });
  saveData();
  alert("Participant added");
}

// ========== VIEW EVENTS ==========
function loadEventsTable() {
  const table = document.getElementById("eventsTable");
  if (!table) return;

  events.forEach(e => {
    const row = table.insertRow();
    row.innerHTML = `
      <td>${e.id}</td>
      <td>${e.name}</td>
      <td>${e.date}</td>
      <td>${e.cap}</td>
      <td>${e.registered.length}</td>
      <td><button onclick="viewRegistrations(${e.id})">View</button></td>
    `;
  });
}

// ========== VIEW REGISTERED STUDENTS ==========
function viewRegistrations(eventId) {
  const ev = events.find(e => e.id === eventId);
  if (!ev || ev.registered.length === 0)
    return alert("No students registered");

  let list = ev.registered.map(s => `${s.name} (${s.email})`).join("\n");
  alert(`Registered Students for ${ev.name}:\n\n${list}`);
}

// ========== VIEW PARTICIPANTS ==========
function loadParticipantsTable() {
  const table = document.getElementById("participantsTable");
  if (!table) return;

  participants.forEach(p => {
    const row = table.insertRow();
    row.innerHTML = `
      <td>${p.id}</td>
      <td>${p.name}</td>
      <td>${p.email}</td>
    `;
  });
}

// ========== REGISTER EVENT ==========
function loadRegisterDropdowns() {
  if (regEventSelect)
    events.forEach(e =>
      regEventSelect.innerHTML += `<option value="${e.id}">${e.name}</option>`
    );

  if (regPartSelect)
    participants.forEach(p =>
      regPartSelect.innerHTML += `<option value="${p.id}">${p.name}</option>`
    );
}

function registerParticipantFromDropdown() {
  const eventId = Number(regEventSelect.value);
  const partId = Number(regPartSelect.value);

  const ev = events.find(e => e.id === eventId);
  const p = participants.find(p => p.id === partId);

  if (!ev || !p) return alert("Select both");

  if (ev.registered.some(r => r.id === p.id))
    return alert("Already registered");

  if (ev.registered.length >= ev.cap)
    return alert("Event full");

  ev.registered.push(p);
  saveData();
  alert("Registered successfully");
}

// ========== DROPDOWN ==========
function toggleDropdown() {
  dropdownMenu.style.display =
    dropdownMenu.style.display === "block" ? "none" : "block";
}

// ========== AUTO LOAD ==========
document.addEventListener("DOMContentLoaded", () => {
  loadEventsTable();
  loadParticipantsTable();
  loadRegisterDropdowns();
});
