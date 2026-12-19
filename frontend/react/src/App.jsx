import { useState } from "react";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "http://localhost:8080";

export default function App() {
  const [service, setService] = useState("bus");
  const [form, setForm] = useState({
    customerName: "", source: "", destination: "", journeyDate: "", seats: 1
  });
  const [result, setResult] = useState("Your booking result will appear here.");

  function update(event) {
    setForm({ ...form, [event.target.name]: event.target.value });
  }

  async function submit(event) {
    event.preventDefault();
    setResult("Submitting booking...");
    try {
      const response = await fetch(`${API_BASE_URL}/api/${service}/api/bookings`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ ...form, seats: Number(form.seats) })
      });
      const body = await response.json();
      setResult(JSON.stringify(body, null, 2));
    } catch (error) {
      setResult(`API request failed: ${error.message}`);
    }
  }

  return <main className="page">
    <p className="eyebrow">UNIFIED TRANSPORT</p>
    <h1>Book your journey</h1>
    <p>One interface for bus and train booking APIs.</p>
    <form className="panel" onSubmit={submit}>
      <label>Transport
        <select value={service} onChange={e => setService(e.target.value)}>
          <option value="bus">Bus</option><option value="train">Train</option>
        </select>
      </label>
      {[
        ["customerName", "Customer name", "text"],
        ["source", "From", "text"],
        ["destination", "To", "text"],
        ["journeyDate", "Journey date", "date"],
        ["seats", "Seats (1–6)", "number"]
      ].map(([name, label, type]) => <label key={name}>{label}
        <input name={name} type={type} min={type === "number" ? 1 : undefined}
          max={type === "number" ? 6 : undefined} required value={form[name]} onChange={update} />
      </label>)}
      <button>Book journey</button>
      <pre>{result}</pre>
    </form>
  </main>;
}
