# API smoke tests

## Bus service

```bash
curl -i http://localhost:8081/health
curl -i http://localhost:8081/api/buses
curl -i -X POST http://localhost:8081/api/bookings \
  -H 'Content-Type: application/json' \
  -d '{"customerName":"Asha","source":"Vijayawada","destination":"Hyderabad","journeyDate":"2027-01-15","seats":2}'
```

## Train service

```bash
curl -i http://localhost:8082/health
curl -i http://localhost:8082/api/trains
curl -i -X POST http://localhost:8082/api/bookings \
  -H 'Content-Type: application/json' \
  -d '{"customerName":"Ravi","source":"Nellore","destination":"Chennai","journeyDate":"2027-01-15","seats":1}'
```

## Through NGINX

```bash
curl -i http://localhost:8080/api/bus/health
curl -i http://localhost:8080/api/train/health
```
