# Spring Boot 3.2.0 + Spring Security HelloWorld API

A Spring Boot **3.2.0** project featuring:

- `POST /login` — Username/password authentication API backed by Spring Security (`test` / `123456`), returning a signed JWT token.
- `GET /hello` — Protected endpoint requiring a valid `Authorization: Bearer <token>` header; returns `"Hello World"`.

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Security 6 (stateless JWT authentication)
- JJWT 0.12.5
- Maven

## Default Credentials

- **Username**: `test`
- **Password**: `123456`

## Run Locally

```bash
mvn spring-boot:run
```

The server starts on `http://localhost:8080`.

## Run Tests

```bash
mvn test
```

## API Usage

### 1. Access `/hello` without authentication (401 Unauthorized)

```bash
curl -i http://localhost:8080/hello
```

### 2. Login with username and password

```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456"}'
```

Response:

```json
{
  "token": "<jwt-token>",
  "tokenType": "Bearer",
  "username": "test",
  "expiresIn": 3600
}
```

### 3. Access `/hello` with the JWT token

```bash
curl -H "Authorization: Bearer <jwt-token>" http://localhost:8080/hello
```

Response:

```text
Hello World
```
