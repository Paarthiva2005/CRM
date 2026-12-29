# Run the backend with Docker

Docker runs 2 containers that work together:

| Container | What it is | Image |
|---|---|---|
| `employee-db` | PostgreSQL database | `postgres:16-bookworm`, downloaded from Docker Hub |
| `backend` | Spring Boot backend on port 8088 | `credcrm-backend`, built from the `Dockerfile` |

## What you need

- Docker Desktop.
- The project folder.
- A `.env` file in the project folder with `POSTGRES_DB`, `POSTGRES_USER`, `POSTGRES_PASSWORD`, `JWT_SECRET`, `JWT_EXPIRATION_MS`, `SUPER_ADMIN_EMAIL` and `SUPER_ADMIN_PASSWORD`. The backend owner shares these values privately. They never go in git.

Java, Maven and PostgreSQL don't need to be installed. They're inside the images.

## Commands

Run these in the project folder.

Start both containers. The first time, this builds the backend image:
```powershell
docker compose up --build -d
```

See the backend log:
```powershell
docker compose logs -f backend
```

Stop both containers. The data is kept:
```powershell
docker compose down
```

After changing the Java code, rebuild and restart only the backend:
```powershell
docker compose up --build -d backend
```

## How the two containers talk

- Compose puts both containers on one private network.
- The backend reaches the database by its service name, at `employee-db:5432`, set by `DB_HOST` and `DB_PORT` in `docker-compose.yaml`.
- From your own computer, the database is at `localhost:5434`, and the backend is at `http://localhost:8088`, the same as before. The frontend doesn't change.

## Good to know

- Port 8088 can only be used by one backend at a time. Stop the IntelliJ run before starting the Docker backend, or the other way round.
- The data lives in the Docker volume `crm_employee_management_pgdata`. `docker compose down -v` deletes it, so don't add `-v` unless you want an empty database.
