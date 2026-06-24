# BFHL API

Spring Boot REST API for the BFHL challenge.

## Run Locally

```bash
mvn spring-boot:run
```

POST endpoint:

```text
http://localhost:8080/bfhl
```

Example request:

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

## Configure Submission Details

Update `src/main/resources/application.properties`:

```properties
app.user.full-name=your full name
app.user.date-of-birth=ddmmyyyy
app.user.email=your.email@example.com
app.user.roll-number=YOUR_ROLL_NUMBER
```

The API builds `user_id` as `full_name_ddmmyyyy` with lowercase words joined by underscores.

## Test

```bash
mvn test
```

## Deploy

### Render

1. Push this project to GitHub.
2. Create a new Render Web Service from the repo.
3. Use:
   - Build command: `mvn clean package -DskipTests`
   - Start command: `java -jar target/bfhl-api-0.0.1-SNAPSHOT.jar`
4. Add environment-specific values by editing `application.properties` before pushing, or by setting these env vars:
   - `APP_USER_FULL_NAME`
   - `APP_USER_DATE_OF_BIRTH`
   - `APP_USER_EMAIL`
   - `APP_USER_ROLL_NUMBER`

Submit the deployed endpoint with `/bfhl`, for example:

```text
https://your-service.onrender.com/bfhl
```

# bajaj_eval1
