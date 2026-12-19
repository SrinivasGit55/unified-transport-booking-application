import pytest
from train_booking.app import create_app


@pytest.fixture()
def client():
    app = create_app({"TESTING": True, "DATABASE_ENABLED": False})
    return app.test_client()


def valid_payload():
    return {
        "customerName": "Test User",
        "source": "Nellore",
        "destination": "Chennai",
        "journeyDate": "2027-01-15",
        "seats": 2,
    }


def test_health(client):
    response = client.get("/health")
    assert response.status_code == 200
    assert response.json["status"] == "UP"


def test_list_trains(client):
    response = client.get("/api/trains")
    assert response.status_code == 200
    assert len(response.json) >= 1


def test_create_booking(client):
    response = client.post("/api/bookings", json=valid_payload())
    assert response.status_code == 201
    assert response.json["service"] == "TRAIN"
    assert response.json["status"] == "CONFIRMED"


@pytest.mark.parametrize("field,value", [
    ("source", " "), ("destination", ""), ("customerName", " ")
])
def test_rejects_blank_fields(client, field, value):
    payload = valid_payload()
    payload[field] = value
    assert client.post("/api/bookings", json=payload).status_code == 400


def test_rejects_same_cities(client):
    payload = valid_payload()
    payload["destination"] = payload["source"]
    assert client.post("/api/bookings", json=payload).status_code == 400


def test_rejects_invalid_seats(client):
    payload = valid_payload()
    payload["seats"] = 0
    assert client.post("/api/bookings", json=payload).status_code == 400


def test_rejects_invalid_date(client):
    payload = valid_payload()
    payload["journeyDate"] = "15-01-2027"
    assert client.post("/api/bookings", json=payload).status_code == 400
