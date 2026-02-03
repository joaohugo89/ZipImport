# ZipImport 🚀

**ZipImport** is a small Spring Boot service that imports LinkedIn export ZIP files. It extracts CSVs from an uploaded ZIP, parses profile, positions and certifications data, and persists them into a PostgreSQL database.

---

## ✨ Features

- Upload a LinkedIn ZIP and import data into the DB (Profile, Experiences, Certifications)
- Inspect ZIP contents without importing
- Uses Flyway for DB migrations
- Exposes a simple REST API
- OpenAPI / Swagger UI available (via springdoc)

## 🔖 Status

**Beta** — This project is currently in an early/beta stage. Relevant LinkedIn CSV schema samples and additional documentation will be added to this repository when needed to help consumers, integrators, and for testing purposes.

---

## 🧩 Project structure (high level)

- `src/main/java` — application sources
  - `controller` — REST endpoints
  - `application/service` — import & ZIP inspection logic
  - `infrastructure/parser` — CSV parsers
  - `infrastructure/persistence` — JPA repositories and entities
- `src/main/resources/db/migration` — Flyway SQL migrations (e.g. `V1_create_table.sql`)

---

## Requirements

- Java 21
- Maven (or use the included Maven Wrapper)
- PostgreSQL (defaults shown below)

---

## ⚙️ Configuration

Defaults are in `src/main/resources/application.properties`:

```text
server.port=8081
spring.datasource.url=jdbc:postgresql://localhost:5432/zip_import_db
spring.datasource.username=postgres
spring.datasource.password=admin
spring.flyway.enabled=true
```

You can override these via environment variables or a profile.

---

## 🚀 Quickstart (local)

1. Start a local PostgreSQL for development (example using Docker):

```bash
# create a database named zip_import_db
docker run --rm -e POSTGRES_PASSWORD=admin -e POSTGRES_USER=postgres -e POSTGRES_DB=zip_import_db -p 5432:5432 postgres:15
```

2. Run the app with the Maven wrapper (Windows):

```powershell
./mvnw.cmd spring-boot:run
```

or build and run the jar:

```bash
./mvnw.cmd -DskipTests package
target\ZipImport-0.0.1-SNAPSHOT.jar
java -jar target/ZipImport-0.0.1-SNAPSHOT.jar
```

3. Open the API docs (Swagger UI):

- http://localhost:8081/swagger-ui.html or http://localhost:8081/swagger-ui/index.html

---

## 📦 API

Base path: `http://localhost:8081/internal/linkedin`

### POST /zip/entries
- Description: Inspect a ZIP and list entries
- Request: multipart/form-data with field `file` (the ZIP file)
- Response: JSON array of entries with `name`, `size`, `directory` flags

Example (curl):

```bash
curl -X POST -F "file=@/path/to/linkedin.zip" http://localhost:8081/internal/linkedin/zip/entries
```

### POST /import
- Description: Import CSV files found inside the ZIP into the DB
- Expected CSV filenames in the root of the ZIP:
  - `Profile.csv`
  - `Positions.csv`
  - `Certifications.csv`
- Request: multipart/form-data with field `file` (the ZIP file)
- Response: `ImportResultDTO` with `status`, `profile`, `experiences`, `certifications`

Example (curl):

```bash
curl -X POST -F "file=@/path/to/linkedin.zip" http://localhost:8081/internal/linkedin/import
```

---

## 🗄️ Database & Migrations

Flyway is enabled and will run migrations on startup. The initial migration `V1_create_table.sql` creates the following tables:

- `profiles`
- `experiences`
- `certifications`

No manual migration steps are required for local development if the DB connection is configured correctly.

---

## 🧪 Tests

Run unit/integration tests with Maven:

```bash
./mvnw.cmd test
```

---

## 🛠 Development notes

- Parsers expect CSV files with the schemas used by LinkedIn export (see `infrastructure/parser`)
- If you want to change database settings, update `application.properties` or set env vars
- The service uses Feign for optional external calls (check `infrastructure/client`)

---

## 🤝 Contributing

- Fork the repo
- Open a branch for your changes
- Add tests for new behavior
- Send a PR with a clear description

---

## 📄 License

No license is included in the repository. Add a `LICENSE` file (e.g., MIT) if you intend to open-source this project.

---

## 💬 Contact

For questions, open an issue or contact the maintainers via the repository.

---

Made with ❤️ — ZipImport
