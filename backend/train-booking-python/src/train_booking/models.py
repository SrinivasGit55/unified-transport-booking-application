from .app import db


class TrainBooking(db.Model):
    __tablename__ = "train_bookings"

    id = db.Column(db.Integer, primary_key=True)
    customer_name = db.Column(db.String(120), nullable=False)
    source = db.Column(db.String(120), nullable=False)
    destination = db.Column(db.String(120), nullable=False)
    journey_date = db.Column(db.Date, nullable=False)
    seats = db.Column(db.Integer, nullable=False)
    status = db.Column(db.String(20), nullable=False)

    def as_dict(self):
        return {
            "bookingId": self.id,
            "service": "TRAIN",
            "customerName": self.customer_name,
            "source": self.source,
            "destination": self.destination,
            "journeyDate": self.journey_date.isoformat(),
            "seats": self.seats,
            "status": self.status,
        }
