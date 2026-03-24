# Clinic Appointment Application

## Run MySQL with Docker

```bash
docker compose up -d
```

MySQL configuration:
- Host: `localhost`
- Port: `3306`
- Database: `clinic_db`
- Username: `clinic_user`
- Password: `clinic_pass`

Schema and seed data are initialized from:
- `docker/mysql/init/01_schema.sql`
- `docker/mysql/init/02_seed.sql`

## Run Spring Boot

```bash
mvn spring-boot:run
```

Home page:
- `http://localhost:8080/home`

## Reset database

If you need to rerun init scripts from scratch:

```bash
docker compose down -v
docker compose up -d
```
