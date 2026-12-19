from datetime import date
from itertools import count

_booking_ids = count(1000)


def validate_booking(payload: dict) -> dict:
    if not isinstance(payload, dict):
        raise ValueError("A JSON object is required.")

    required = ("customerName", "source", "destination", "journeyDate", "seats")
    if any(payload.get(key) is None or str(payload.get(key)).strip() == "" for key in required):
        raise ValueError("Provide customerName, source, destination, journeyDate and seats.")

    customer = str(payload["customerName"]).strip()
    source = str(payload["source"]).strip()
    destination = str(payload["destination"]).strip()

    if source.casefold() == destination.casefold():
        raise ValueError("Source and destination must be different.")

    try:
        journey_date = date.fromisoformat(str(payload["journeyDate"]))
    except ValueError as exc:
        raise ValueError("journeyDate must use YYYY-MM-DD format.") from exc

    try:
        seats = int(payload["seats"])
    except (TypeError, ValueError) as exc:
        raise ValueError("seats must be a whole number between 1 and 6.") from exc

    if seats < 1 or seats > 6:
        raise ValueError("seats must be a whole number between 1 and 6.")

    return {
        "customer_name": customer,
        "source": source,
        "destination": destination,
        "journey_date": journey_date,
        "seats": seats,
    }


def create_demo_booking(payload: dict) -> dict:
    data = validate_booking(payload)
    return {
        "bookingId": next(_booking_ids),
        "service": "TRAIN",
        "customerName": data["customer_name"],
        "source": data["source"],
        "destination": data["destination"],
        "journeyDate": data["journey_date"].isoformat(),
        "seats": data["seats"],
        "status": "CONFIRMED",
    }
