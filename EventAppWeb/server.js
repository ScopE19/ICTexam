const express = require("express");
const cors = require("cors");
const { Pool } = require("pg");

const app = express();
const PORT = 3000;

app.use(express.json());
app.use(cors());


const pool = new Pool({
  user: "postgres",
  host: "localhost",
  database: "social_app",
  password: "kokosiklove1",
  port: 5432,
});

app.get("/events", async (req, res) => {
  try {
    const result = await pool.query("SELECT * FROM events");
    res.json(result.rows);
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});


app.get("/events/:id", async (req, res) => {
  const id = req.params.id;
  try {
    const result = await pool.query(
      "SELECT * FROM events WHERE id = $1",
      [id]
    );
    res.json(result.rows[0]);
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

app.post("/events", async (req, res) => {
  const { title, description, event_date, location } = req.body;

  try {
    await pool.query(
      "INSERT INTO events (title, description, event_date, location) VALUES ($1, $2, $3, $4)",
      [title, description, event_date, location]
    );
    res.json({ message: "Event created" });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});



app.put("/events/:id", async (req, res) => {
  const id = req.params.id;
  const { title, description, event_date, location } = req.body;

  try {
    await pool.query(
      "UPDATE events SET title=$1, description=$2, event_date=$3, location=$4 WHERE id=$5",
      [title, description, event_date, location, id]
    );
    res.json({ message: "Event updated" });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

app.delete("/events/:id", async (req, res) => {
  const id = req.params.id;

  try {
    await pool.query("DELETE FROM events WHERE id = $1", [id]);
    res.json({ message: "Event deleted" });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});





app.listen(PORT, () => {
  console.log(`Server running on http://localhost:${PORT}`);
});
