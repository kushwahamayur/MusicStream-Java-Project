# MusicStream – Java Music Listening Platform

A starter full-stack project using Java 17, Spring Boot, Spring Data JPA, MySQL, HTML, CSS and JavaScript.

## Features
- Browse and search songs by title or artist
- Upload audio files and stream them in the browser
- Create playlists and add/remove songs through REST endpoints
- Responsive web interface

## Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+

## Run in VS Code / Windows
1. Extract the ZIP and open the `MusicStream` folder in VS Code.
2. Create the database (optional; the JDBC URL can create it automatically):
   `CREATE DATABASE musicstream;`
3. Open `src/main/resources/application.properties` and set `spring.datasource.username` and `spring.datasource.password`.
4. In the project terminal run:
   `mvn clean spring-boot:run`
5. Open `http://localhost:8080`.

## Upload and play
Use the Upload a song form on the home page. Choose an audio file you own or are licensed to stream. Files are stored under the local `music/` directory, and metadata is stored in MySQL.

## API examples
- `GET /api/songs`
- `GET /api/songs/search?q=hello`
- `POST /api/songs` (multipart fields: title, artist, genre, album, audio)
- `GET /api/songs/{id}/stream`
- `POST /api/playlists` JSON: `{"name":"Workout","ownerEmail":"you@example.com"}`
- `POST /api/playlists/{playlistId}/songs/{songId}`
- `DELETE /api/playlists/{playlistId}/songs/{songId}`

## Important notes
- This is a learning-project starter, not a production-ready commercial streaming service.
- The demo does not yet include user registration/login, JWT, role-based admin security, true HTTP byte-range seeking, cloud storage, or payment integration. Add authentication and authorization before exposing upload/delete APIs publicly.
- Only upload and stream audio you own or have permission to distribute.
- Change the database password; never commit real credentials to a public repository.
