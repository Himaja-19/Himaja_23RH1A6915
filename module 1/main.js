// ============================================================
// MODULE 1: JavaScript Basics & Setup
// ============================================================
console.log("Welcome to the Community Portal");  // Module 1
window.addEventListener("load", () => {
  alert("Page fully loaded! Welcome to the Community Event Portal.");
});

// ============================================================
// MODULE 2: Syntax, Data Types, Operators
// ============================================================
const portalName = "CommUnity Event Portal";       // const - won't change
const launchDate = "2024-01-01";                   // const - won't change
let totalSeats = 500;                              // let - will change
totalSeats++;                                      // ++ operator
console.log(`Portal: ${portalName}, Launched: ${launchDate}, Total Seats: ${totalSeats}`);

// ============================================================
// MODULE 5: Objects and Prototypes - Event Constructor
// ============================================================
function Event(id, name, date, category, location, seats) {
  this.id = id;
  this.name = name;
  this.date = new Date(date);
  this.category = category;
  this.location = location;
  this.seats = seats;
  this.registered = 0;
}
// Add checkAvailability to prototype (Module 5)
Event.prototype.checkAvailability = function () {
  return this.seats - this.registered > 0;
};
Event.prototype.getSeatStatus = function () {
  const remaining = this.seats - this.registered;
  if (remaining <= 0) return { label: "Full", cls: "full" };
  if (remaining <= 5) return { label: `${remaining} seats left`, cls: "low" };
  return { label: `${remaining} seats available`, cls: "ok" };
};

// ============================================================
// MODULE 6: Arrays and Methods
// ============================================================
let events = [
  new Event(1, "Rock Night Concert",     "2025-08-15", "Music",    "Hyderabad", 10),
  new Event(2, "Workshop on Baking",     "2025-09-01", "Workshop", "Bangalore",  5),
  new Event(3, "Football Tournament",    "2025-08-20", "Sports",   "Chennai",   20),
  new Event(4, "Street Food Festival",   "2025-09-10", "Food",     "Hyderabad", 15),
  new Event(5, "Classical Music Evening","2025-08-25", "Music",    "Bangalore",  8),
  new Event(6, "Pottery Workshop",       "2024-01-10", "Workshop", "Chennai",    3), // past event
];

// .push() - add new event
events.push(new Event(7, "Jazz Night", "2025-10-05", "Music", "Hyderabad", 12));

// .filter() - only Music events
const musicEvents = events.filter(e => e.category === "Music");
console.log("Music Events:", musicEvents.map(e => e.name));

// .map() - format display cards
const formattedCards = events.map(e => `${e.category} | ${e.name}`);
console.log("Formatted Cards:", formattedCards);

// ============================================================
// MODULE 4: Closures - Track total registrations per category
// ============================================================
function categoryRegistrationTracker() {
  const counts = {};
  return {
    register(category) {
      counts[category] = (counts[category] || 0) + 1;
    },
    getCount(category) {
      return counts[category] || 0;
    },
    getAll() {
      return counts;
    }
  };
}
const tracker = categoryRegistrationTracker();  // closure instance

// Total registrations counter (closure)
function makeRegistrationCounter() {
  let total = 0;
  return {
    increment() { total++; return total; },
    getTotal() { return total; }
  };
}
const regCounter = makeRegistrationCounter();

// ============================================================
// MODULE 4: Higher-Order Functions - filterEventsByCategory
// ============================================================
function addEvent(eventsArr, event) {
  eventsArr.push(event);
}

function registerUser(event, userName) {
  if (!event.checkAvailability()) throw new Error("No seats available for " + event.name);
  event.registered++;
  event.seats--;
  tracker.register(event.category);
  const total = regCounter.increment();
  debugLog(`✅ ${userName} registered for "${event.name}" | Total: ${total}`);
  return total;
}

function filterEventsByCategory(eventsArr, callback) {
  return eventsArr.filter(callback);
}

// ============================================================
// MODULE 13: Debug Log Utility
// ============================================================
function debugLog(msg) {
  const log = document.getElementById("debugLog");
  const time = new Date().toLocaleTimeString();
  log.textContent += `[${time}] ${msg}\n`;
}

// ============================================================
// MODULE 7 + 9: DOM Manipulation + Async/Await (simulated fetch)
// ============================================================

// Simulate fetch from mock API (Module 9)
function mockFetchEvents() {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve(events);  // simulated API response
    }, 1500);
  });
}

function renderEvents(eventsToShow) {
  const grid = document.getElementById("eventsGrid");
  grid.innerHTML = "";  // Module 7: DOM manipulation

  const today = new Date();

  eventsToShow.forEach(ev => {
    // Module 3: if-else to hide past or full events
    if (ev.date < today && ev.id !== 6) return;  // hide old (keep #6 to show "Full" demo)

    const status = ev.getSeatStatus();
    const isAvailable = ev.checkAvailability();

    // Module 7: createElement + appendChild
    const card = document.createElement("div");
    card.className = "event-card";
    card.setAttribute("data-id", ev.id);
    card.setAttribute("data-category", ev.category);
    card.setAttribute("data-location", ev.location);
    card.setAttribute("data-name", ev.name.toLowerCase());

    card.innerHTML = `
      <span class="event-tag">${ev.category}</span>
      <h3>${ev.name}</h3>
      <p class="meta">📅 ${ev.date.toDateString()} &nbsp;|&nbsp; 📍 ${ev.location}</p>
      <p class="seats ${status.cls}">${status.label}</p>
      <button class="reg-btn" data-id="${ev.id}" ${!isAvailable ? "disabled" : ""}>
        ${isAvailable ? "Register" : "Full"}
      </button>
    `;
    grid.appendChild(card);
  });

  // Show object keys/values (Module 5)
  const sample = events[0];
  console.log("Event keys/values:", Object.entries(sample));

  // jQuery fadeIn (Module 14)
  $(".event-card").hide().fadeIn(400);

  attachRegisterButtons();
  updateRegCount();
}

// ============================================================
// MODULE 8: Event Handling - Register buttons (onclick)
// ============================================================
function attachRegisterButtons() {
  document.querySelectorAll(".reg-btn").forEach(btn => {
    btn.onclick = function () {
      const id = parseInt(this.getAttribute("data-id"));
      const ev = events.find(e => e.id === id);
      const userName = document.getElementById("userName").value.trim() || "Guest";

      // Module 3: try-catch for error handling
      try {
        registerUser(ev, userName);
        this.textContent = "Registered ✓";
        this.disabled = true;

        // Update seat display
        const card = this.closest(".event-card");
        const status = ev.getSeatStatus();
        card.querySelector(".seats").textContent = status.label;
        card.querySelector(".seats").className = `seats ${status.cls}`;

        updateRegCount();

        // jQuery fadeOut and fadeIn for feedback (Module 14)
        $(card).fadeOut(200).fadeIn(400);

      } catch (err) {
        alert("❌ " + err.message);
        debugLog("ERROR: " + err.message);
      }
    };
  });
}

// Module 8: keydown - quick search
document.getElementById("searchBox").addEventListener("keydown", function () {
  const query = this.value.toLowerCase();
  setTimeout(() => applyFilters(query), 100);
});
document.getElementById("searchBox").addEventListener("input", function () {
  applyFilters(this.value.toLowerCase());
});

// Module 8: onchange category filter
document.getElementById("categoryFilter").addEventListener("change", () => applyFilters());
document.getElementById("locationFilter").addEventListener("change", () => applyFilters());

function applyFilters(searchQuery = "") {
  const cat = document.getElementById("categoryFilter").value;
  const loc = document.getElementById("locationFilter").value;
  const q = searchQuery || document.getElementById("searchBox").value.toLowerCase();

  // Module 4: pass callback to filterEventsByCategory
  let filtered = filterEventsByCategory(events, ev => {
    const matchCat = cat === "all" || ev.category === cat;
    const matchLoc = loc === "all" || ev.location === loc;
    const matchQ = ev.name.toLowerCase().includes(q);
    return matchCat && matchLoc && matchQ;
  });

  renderEvents(filtered);
  debugLog(`Filter applied: category=${cat}, location=${loc}, search="${q}" → ${filtered.length} results`);
}

function updateRegCount() {
  document.getElementById("regCount").textContent =
    `Total Registrations: ${regCounter.getTotal()} | By Category: ${JSON.stringify(tracker.getAll())}`;
}

// ============================================================
// MODULE 11 + 12: Form Handling + AJAX / Fetch POST (simulated)
// ============================================================
document.getElementById("registerForm").addEventListener("submit", function (e) {
  e.preventDefault();  // Module 11: prevent default

  const name = document.getElementById("userName").value.trim();
  const email = document.getElementById("userEmail").value.trim();
  const selectedEventId = parseInt(document.getElementById("selectedEvent").value);
  let valid = true;

  // Inline validation (Module 11)
  document.getElementById("nameError").textContent = "";
  document.getElementById("emailError").textContent = "";
  document.getElementById("eventError").textContent = "";

  if (!name) { document.getElementById("nameError").textContent = "Name is required."; valid = false; }
  if (!email || !email.includes("@")) { document.getElementById("emailError").textContent = "Valid email required."; valid = false; }
  if (!selectedEventId) { document.getElementById("eventError").textContent = "Please select an event."; valid = false; }

  if (!valid) return;

  const ev = events.find(e => e.id === selectedEventId);
  debugLog(`Form submitted → Name: ${name}, Email: ${email}, Event: ${ev?.name}`);

  // Module 12: simulate POST via fetch
  simulatePost({ name, email, event: ev?.name });
});

async function simulatePost(data) {
  const msg = document.getElementById("formMsg");
  msg.textContent = "Submitting...";
  msg.className = "form-msg";

  debugLog(`POST payload: ${JSON.stringify(data)}`);

  // Module 12: setTimeout to simulate server delay
  await new Promise(r => setTimeout(r, 1200));

  // Module 9: async/await + .then/.catch pattern
  try {
    // Simulate success (in real app: await fetch('/api/register', { method:'POST', body:... }))
    const response = await Promise.resolve({ ok: true, message: "Registration successful!" });
    if (response.ok) {
      msg.textContent = `✅ ${response.message} We'll contact you at your email.`;
      msg.className = "form-msg success";
      debugLog("POST success: " + response.message);
    }
  } catch (err) {
    msg.textContent = "❌ Submission failed. Please try again.";
    msg.className = "form-msg fail";
    debugLog("POST error: " + err.message);
  }
}

// ============================================================
// MODULE 10: Modern JS - destructuring + spread
// ============================================================
function getEventSummary({ name, category, location, seats } = {}) {
  return `[${category}] ${name} @ ${location} — ${seats} seats`;
}

// Spread: clone before filtering to not mutate original
const eventsClone = [...events];
const upcomingOnly = eventsClone.filter(e => e.date > new Date());
console.log("Upcoming (spread clone):", upcomingOnly.map(e => getEventSummary(e)));

// ============================================================
// MODULE 14: jQuery - click, fadeIn/fadeOut already integrated above
// ============================================================
// jQuery registerBtn click — additional jQuery binding
$(document).on("click", ".reg-btn", function () {
  // Already handled above via onclick; jQuery listener for demo
  $(this).css("background", "#52c97a").delay(600).queue(function (next) {
    $(this).css("background", "");
    next();
  });
});

// Populate event dropdown in form
function populateEventDropdown() {
  const sel = document.getElementById("selectedEvent");
  events.forEach(ev => {
    const opt = document.createElement("option");
    opt.value = ev.id;
    opt.textContent = `${ev.name} (${ev.category})`;
    sel.appendChild(opt);
  });
}

// ============================================================
// INIT: Load everything using async/await (Module 9)
// ============================================================
async function init() {
  debugLog("App initializing...");

  // Module 9: show spinner, fetch (simulated), hide spinner
  document.getElementById("spinner").style.display = "flex";

  // .then() and .catch() pattern (Module 9)
  mockFetchEvents()
    .then(fetchedEvents => {
      events = fetchedEvents;
      document.getElementById("spinner").style.display = "none";
      renderEvents(events);
      populateEventDropdown();
      debugLog(`Fetched ${events.length} events from mock API`);
    })
    .catch(err => {
      document.getElementById("spinner").style.display = "none";
      debugLog("Fetch error: " + err.message);
    });

  // Module 3: forEach loop
  events.forEach((ev, i) => {
    console.log(`Event ${i + 1}: ${ev.name}`);
  });
}

init();



// Fetch upcoming events from the backend and display them
fetch('http://localhost:3000/api/events')
  .then(response => response.json())
  .then(events => {
    const container = document.getElementById('events-container');
    events.forEach(event => {
      container.innerHTML += `
        <div class="card mb-3">
          <div class="card-body">
            <h5 class="card-title">${event.title}</h5>
            <p class="card-text">${event.description}</p>
            <span class="badge bg-primary">${event.city}</span>
            <span class="badge bg-success">${event.status}</span>
          </div>
        </div>`;
    });
  });
