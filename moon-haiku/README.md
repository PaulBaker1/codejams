# 🌙 Moon Haiku (Spring Boot + Thymeleaf)

## Run
- Dev: `./mvnw spring-boot:run`  (Windows: `mvnw.cmd spring-boot:run`)
- Jar: 
  ```
  ./mvnw clean package -DskipTests
  java -jar target/moon-haiku-0.0.1-SNAPSHOT.jar
  ```

App: http://localhost:8080

## 90-Second Demo Script
1) Open `/` → “🌙 Moon Haiku” with a moody purple gradient.
2) Read the 3-line haiku (mention: seeded, no DB for speed).
3) Click **New Haiku** → show another poem (randomized).
4) Press **R** key → quick refresh (keyboard shortcut).
5) Point out design touches: crescent icon, moon-glow title.
6) Close with roadmap: user submissions, persistence (H2), share links.

## Troubleshooting
- Port in use: stop the other app or run jar with `--server.port=9090`.
- Rebuild from clean: `./mvnw clean` then run again.
