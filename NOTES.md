# Dev Notes - Concepts & Procedures

## Java & Spring Boot Setup

### Creating a Spring Boot Project
1. Go to start.spring.io
2. Select: Maven, Java, latest stable Spring Boot version
3. Fill in metadata (Group, Artifact, Name)
4. Select YAML for config
5. Add dependencies: Spring Web, Spring Data JPA, PostgreSQL Driver
6. Generate and unzip into project folder
7. Open in VS Code with:
   - Extension Pack for Java (Microsoft)
   - Spring Boot Extension Pack (VMware)
8. Run with: `.\mvnw spring-boot:run`

### Running from VS Code (instead of the terminal)
- `mvn spring-boot:run` just compiles the code, builds the classpath, and calls `main` in the `@SpringBootApplication` class
- With the Java extensions installed, open that class and click **Run | Debug** above `main` (or press F5)
- Spring Boot Dashboard (sidebar) also has start/stop buttons
- `.vscode/launch.json` = saved run settings (profiles, environment variables)
- Use **Debug** + breakpoints to pause a live request and inspect variables
- Gotcha: environment variables set in your terminal may not exist when VS Code launches the app

### Project File Structure
```
src/main/java/com/group/project/   ← all Java source files live here
src/main/resources/                ← application.yaml lives here
```

### application.yaml Database Config
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/your_database
    username: postgres
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

---

## PostgreSQL

### Installation
- Download from postgresql.org/download
- Remember the password you set for the postgres user
- Add to PATH: `C:\Program Files\PostgreSQL\{version}\bin`
- Connect via: `& "C:\Program Files\PostgreSQL\{version}\bin\psql.exe" -U postgres`

### Key Commands
```sql
CREATE DATABASE dbname;   -- create a new database
\l                        -- list all databases
\q                        -- quit psql
```

---

## JPA Entities

### What is an Entity?
A Java class that maps to a database table. Each field maps to a column.

### Basic Entity Setup
```java
@Entity
@Table(name = "table_name")   // use if class name conflicts with SQL reserved words
public class MyClass {

    @Id
    @GeneratedValue
    Long id;

    String name;

    // no-argument constructor required by JPA
    public MyClass() {}
}
```

### @GeneratedValue & IDs
- `@GeneratedValue` means the **database** picks the ID (1, 2, 3...), so any ID sent in a create request is ignored
- This is intended: the client doesn't know which IDs are taken and shouldn't be trusted to pick them
- **Surrogate key** = meaningless ID the database uses (`id`)
- **Natural key** = something meaningful to humans (`journalName`)

### Unique Constraints
- **Unique constraint** = the database refuses duplicate values in a column
- **Composite unique constraint** = the *combination* of columns must be unique (e.g. user + journalName)
- Checking for duplicates in code alone isn't enough: two requests at the same moment can both pass the check. The database constraint is what actually guarantees it
- **Index** = helps the database look up a column quickly (look into this for name-based lookups)

### Relationship Annotations
- `@ManyToOne` — many of this entity belong to one of another (e.g. many entries → one user)
- `@OneToMany` — one of this entity has many of another (e.g. one journal → many entries)
- `@ManyToMany` — many of this entity relate to many of another (e.g. users ↔ journals)

---

## Repositories

### What is a Repository?
An interface that gives you automatic database operations (save, find, delete) without writing SQL.

### Basic Repository Setup
```java
public interface MyRepository extends JpaRepository<MyEntity, Long> {
    // JPA provides: save(), findAll(), findById(), delete() automatically
}
```
- First type parameter = the entity class
- Second type parameter = the type of the primary key

---

## Controllers

### What is a Controller?
Handles incoming HTTP requests and returns responses. Sits between the client and the repository.

### Basic Controller Setup
```java
@RestController
public class MyController {

    @Autowired
    MyRepository myRepository;

    @GetMapping("/path")
    public List<MyEntity> getAll() {
        return myRepository.findAll();
    }

    @PostMapping("/path")
    public MyEntity create(@RequestBody MyEntity entity) {
        return myRepository.save(entity);
    }
}
```

### HTTP Methods
- `@GetMapping` — retrieve data (READ)
- `@PostMapping` — create new data (CREATE)
- `@PutMapping` — update existing data (UPDATE)
- `@DeleteMapping` — delete data (DELETE)

### Request Data vs Response Data
- Think about data going **in** (requests) and **out** (responses) separately
- A field can be read-only to the client: shown in responses, ignored in requests (look up `@JsonProperty` and its `access` option)
- **DTO** (e.g. `CreateJournalRequest`) = a separate class holding only the fields a client is allowed to send. Keeps the database entity separate from what the API exposes

### Error Handling
- Saving a duplicate that breaks a unique constraint throws `DataIntegrityViolationException`
- Catch it and send a clear error instead of a 500
- `@ExceptionHandler` + `@ControllerAdvice` = handle an exception the same way across the whole app
- Gotcha: JPA may not hit the database until the transaction ends, so the exception can show up later than `save()` (look up `saveAndFlush()`)

### Common Status Codes
- `200 OK` — success
- `201 Created` — new thing was created
- `404 Not Found` — doesn't exist
- `409 Conflict` — clashes with existing data (e.g. duplicate journal name)
- `500 Internal Server Error` — something broke on the server

---

## JSON & Postman

### JSON Object Structure
```json
{
    "fieldName": "value",
    "nestedObject": {
        "fieldName": "value"
    }
}
```

### Getter/Setter Naming Convention
Spring Boot uses getter names to determine JSON field names:
- `getName()` → `"name"` in JSON
- `getUserEmail()` → `"userEmail"` in JSON
- Make sure getter names match the field names you want in your API responses

### Testing with Postman
- GET request → paste URL and hit Send
- POST request → select POST, go to Body → raw → JSON, write JSON object, hit Send
- To reference an existing entity in a POST, just send its id:
```json
{
    "relatedEntity": {
        "id": 1
    }
}
```
  (This may change once journals are referenced by name instead of ID)

### Postman Setup
- Use the **desktop app**: the web version can't reach `localhost` without an extra agent
- **Collection** = folder of saved requests (one for Silver Sniffle). Save requests with Ctrl+S
- **Environment** = set of variables. "Local" environment with `baseUrl` = `http://localhost:8080`
- Write URLs as `{{baseUrl}}/path` so changing the port or deploying only means changing one variable
- Picking Body → raw → JSON sets the `Content-Type: application/json` header automatically
- Check the status code, the response body, and the time for every request
- Guess what a request will return *before* hitting Send
- **Scripts** tab = small automated checks (e.g. "status should be 200")
- Simulating users for now (no logins yet): keep "who is making this request" in one place (e.g. an `X-User-Id` header) so it's easy to swap for real logins later

### Other Ways to Test Endpoints
- **Browser** — GET requests only, zero setup
- **REST Client extension (VS Code)** — write requests in a `.http` file, send from the editor
- **curl** — command line, available everywhere
- **Spring tests** (`@SpringBootTest` + `MockMvc`) — automated tests that check endpoints for you

---

## Frontend & App Architecture

### How the Pieces Fit
```
[PWA on desktop/phone] ──┐
[Postman]              ──┴──> Spring Boot API ──> PostgreSQL
```
- The Spring Boot app is the **backend**. Any **client** (web page, phone app, Postman) talks to it over HTTP
- Postman is currently standing in for the frontend
- A shared journal needs one central server no matter what the client is

### Client Options Considered
- **Server-rendered pages** (Thymeleaf) — Spring sends whole HTML pages
- **Separate frontend** (React, Vue, etc.) — JavaScript app that calls the JSON API
- **Native apps** — separate app per platform (Kotlin, Swift)
- **Flutter** (Dart) / **Kotlin Compose Multiplatform** — one codebase for desktop + mobile, app store apps
- **JavaFX** — Java desktop toolkit, awkward on mobile
- **PWA** — installable web app that opens in its own window

### Decision: Progressive Web App (PWA)
The goal for this project is meant to be a diary/journal app that multiple people can be a part of and contribute to.
This will be implemented as a Progressive Web App (PWA). This is for the user experience, it is more intuitive to avoid dealing with
typing in any addresses or dealing with different endpoints directly. Easier to have a UI that is easier to read and manage.
PWA will be used instead of a standalone app using Flutter simply because it is easier to manage since you can write one block
of code for all platforms, update as users will get all of the changes directly from devs, and deploy by avoiding having to work with
Apple and Google for platforming hoops, this also lets go of the app store ability to be found by users, and instead adopts a more
word of mouth or small community feel. It also avoids getting the app feeling like a transaction.
It also only requires working in commonly used languages and tools like HTML, CSS, JavaScript (or TS).

### PWA Concepts to Look Up
- **Web app manifest** + **service worker** = what makes a web app installable
- **Web Push** = notifications (iPhone requires the app to be added to the home screen first)
- **HTML canvas** = drawings (decide: save as an image or as stroke data)
- **Capacitor** = wraps a PWA into an app store app if ever needed

---

## Git Workflow
```
git add .
git commit -m "message"
git push origin dev
git checkout main
git merge dev
git push origin main
git checkout dev
```

## Common Issues & Fixes
- `user` is a reserved word in PostgreSQL → use `@Table(name = "users")`
- JPA requires a no-argument constructor on every entity class
- Getter names determine JSON field names — mismatches cause null values in responses
- `psql` not recognized → add PostgreSQL bin folder to system PATH
- `mvnw` not recognized → use `.\mvnw` in PowerShell
- ID sent in a create request is ignored → expected, `@GeneratedValue` lets the database assign it