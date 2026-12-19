# System overview

## Service boundaries

| Component | Technology | Responsibility |
|---|---|---|
| Bus API | Java / Spring Boot | Bus routes and bus bookings |
| Train API | Python / Flask | Train routes and train bookings |
| API gateway | NGINX | Stable entry point and path routing |
| Bus database | MySQL | Bus booking persistence |
| Train database | PostgreSQL | Train booking persistence |
| Plain frontend | HTML/CSS/JS | Lightweight browser client |
| React frontend | React + Vite | Component-based browser client |

## Request flow

1. Browser sends a JSON booking request to `/api/bus/api/bookings` or `/api/train/api/bookings`.
2. NGINX forwards the request to the corresponding backend.
3. Backend validates required fields and seat count.
4. Backend creates a booking record (database mode) or demo response (demo mode).
5. Backend returns JSON with HTTP 201 or a validation error with HTTP 400.

## Important design note

The two services own separate data stores. The bus API must not directly read or write the train database, and vice versa. In a later iteration, authentication, payment, inventory reservation, and distributed transaction concerns can be introduced as separate learning topics.
