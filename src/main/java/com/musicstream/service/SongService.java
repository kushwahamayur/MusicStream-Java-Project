package com.musicstream.service;
import com.musicstream.entity.Song;
import com.musicstream.repository.SongRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class SongService {
 private final SongRepository repo;
 public SongService(SongRepository repo){this.repo=repo;}
 public List<Song> all(){return repo.findAll();}
 public List<Song> search(String q){return repo.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(q,q);}
 public Song add(Song song){return repo.save(song);}
 public Song get(Long id){return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Song not found: "+id));}
 public void delete(Long id){repo.delete(get(id));}
}
