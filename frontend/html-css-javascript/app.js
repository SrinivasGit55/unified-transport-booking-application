const API_BASE_URL = "http://localhost:8080";

document.getElementById("booking-form").addEventListener("submit", async (event) => {
  event.preventDefault();
  const service = document.getElementById("service").value;
  const payload = {
    customerName: document.getElementById("customerName").value,
    source: document.getElementById("source").value,
    destination: document.getElementById("destination").value,
    journeyDate: document.getElementById("journeyDate").value,
    seats: Number(document.getElementById("seats").value)
  };
  const result = document.getElementById("result");
  result.textContent = "Submitting booking...";
  try {
    const response = await fetch(`${API_BASE_URL}/api/${service}/api/bookings`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });
    const body = await response.json();
    result.textContent = JSON.stringify(body, null, 2);
  } catch (error) {
    result.textContent = `Could not contact the API gateway: ${error.message}`;
  }
});
