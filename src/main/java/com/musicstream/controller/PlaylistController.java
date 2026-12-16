package com.musicstream.controller;
import com.musicstream.entity.*;
import com.musicstream.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/playlists") @CrossOrigin
public class PlaylistController {
 private final PlaylistRepository playlists; private final SongRepository songs;
 public PlaylistController(PlaylistRepository p,SongRepository s){playlists=p;songs=s;}
 @GetMapping public List<Playlist> all(){return playlists.findAll();}
 @PostMapping public Playlist create(@RequestBody CreatePlaylist request){return playlists.save(new Playlist(request.name(),request.ownerEmail()));}
 @PostMapping("/{playlistId}/songs/{songId}")
 public Playlist addSong(@PathVariable Long playlistId,@PathVariable Long songId){
  Playlist p=playlists.findById(playlistId).orElseThrow(()->new IllegalArgumentException("Playlist not found"));
  Song s=songs.findById(songId).orElseThrow(()->new IllegalArgumentException("Song not found"));
  if(p.getSongs().stream().noneMatch(x->x.getId().equals(songId)))p.getSongs().add(s);
  return playlists.save(p);
 }
 @DeleteMapping("/{playlistId}/songs/{songId}")
 public Playlist removeSong(@PathVariable Long playlistId,@PathVariable Long songId){
  Playlist p=playlists.findById(playlistId).orElseThrow(()->new IllegalArgumentException("Playlist not found"));
  p.getSongs().removeIf(x->x.getId().equals(songId)); return playlists.save(p);
 }
 public record CreatePlaylist(String name,String ownerEmail){}
}
