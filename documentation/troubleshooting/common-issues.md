# Common issues

| Symptom | Likely cause | First check |
|---|---|---|
| Maven cannot resolve dependencies | Network/repository issue | `mvn -U test` and Maven settings |
| Java API does not start | Port already in use or wrong JDK | `java -version`, `ss -lntp` |
| Python import fails | Package not installed in active venv | `which python`, `python -m pip show train-booking` |
| Python DB connection fails | PostgreSQL unavailable or URL incorrect | Check `DATABASE_URL` and DB service |
| Browser fetch fails | API not running, gateway route, or CORS | Test API with `curl` before browser |
| NGINX returns 502 | Upstream service unavailable | Check service ports and NGINX error log |
| Booking returns 400 | Invalid or missing request fields | Inspect JSON body and API error message |
