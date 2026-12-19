# Local setup checklist

## Java API
1. Install a supported JDK (8, 11, 17, or 21 for this Spring Boot 2.7 baseline).
2. Install Maven.
3. Run `mvn test`.
4. Run `mvn spring-boot:run`.
5. Check `curl http://localhost:8081/health`.

## Python API
1. Install Python 3.12 or newer.
2. Create and activate a virtual environment.
3. Run `python -m pip install -e '.[dev]'`.
4. Run `python -m pytest -v`.
5. Run `python -m train_booking`.
6. Check `curl http://localhost:8082/health`.

## Gateway
1. Install NGINX.
2. Review `api-gateway/nginx.conf`.
3. Configure the site and validate with `nginx -t`.
4. Reload NGINX.
5. Check `curl http://localhost:8080/health`.

## Databases
- Execute `databases/mysql/init.sql` in MySQL.
- Create a PostgreSQL database and execute `databases/postgresql/init.sql`.
- Set database credentials through environment variables.
- Never use the example credentials in a real environment.
