package com.musicstream.controller;

import com.musicstream.entity.Song;
import com.musicstream.service.SongService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.file.*;
import java.util.*;

@RestController
@RequestMapping("/api/songs")
@CrossOrigin
public class SongController {
    private final SongService service;
    private final Path musicDir = Paths.get("music").toAbsolutePath().normalize();

    public SongController(SongService service) {
        this.service = service;
        try {
            Files.createDirectories(musicDir);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping
    public List<Song> all() {
        return service.all();
    }

    @GetMapping("/search")
    public List<Song> search(@RequestParam(defaultValue = "") String q) {
        return service.search(q);
    }

    @GetMapping("/{id}")
    public Song one(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Song upload(@RequestParam String title, @RequestParam(required = false) String artist,
            @RequestParam(required = false) String genre, @RequestParam(required = false) String album,
            @RequestParam MultipartFile audio) throws IOException {
        if (audio.isEmpty())
            throw new IllegalArgumentException("Choose an audio file");
        String original = Paths.get(Objects.requireNonNull(audio.getOriginalFilename())).getFileName().toString();
        String safe = UUID.randomUUID() + "_" + original.replaceAll("[^a-zA-Z0-9._-]", "_");
        Files.copy(audio.getInputStream(), musicDir.resolve(safe), StandardCopyOption.REPLACE_EXISTING);
        return service.add(new Song(title, artist, genre, album, safe));
    }

    @GetMapping("/{id}/stream")
    public ResponseEntity<?> stream(@PathVariable Long id) throws IOException {
        Song song = service.get(id);
        Path path = musicDir.resolve(song.getFileName()).normalize();
        if (!path.startsWith(musicDir) || !Files.exists(path))
            return ResponseEntity.notFound().build();
        byte[] data = Files.readAllBytes(path);
        String type = Files.probeContentType(path);
        if (type == null)
            type = "audio/mpeg";
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(type))
                .header(HttpHeaders.ACCEPT_RANGES, "bytes").body(data);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
