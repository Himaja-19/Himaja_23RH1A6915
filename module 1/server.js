console.log("Server starting...");
const express = require('express');
const mysql = require('mysql2');
const cors = require('cors');

const app = express();
app.use(cors());
app.use(express.json());

// Connect to your MySQL database
const db = mysql.createConnection({
  host: 'localhost',
  user: 'root',
  password: 'Bangtan_7', // ← change this
  database: 'event_portal'
});

db.connect(err => {
  if (err) { console.error('DB connection failed:', err); return; }
  console.log('✅ Connected to MySQL!');
});

// API route: get all upcoming events
app.get('/api/events', (req, res) => {
  db.query("SELECT * FROM Events WHERE status='upcoming' ORDER BY start_date", (err, results) => {
    if (err) return res.status(500).json({ error: err });
    res.json(results);
  });
});

// API route: get all users
app.get('/api/users', (req, res) => {
  db.query("SELECT * FROM Users", (err, results) => {
    if (err) return res.status(500).json({ error: err });
    res.json(results);
  });
});

app.listen(3000, () => console.log('🚀 Server running at http://localhost:3000'));