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