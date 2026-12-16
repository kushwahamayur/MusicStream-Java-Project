package com.musicstream.repository;
import com.musicstream.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SongRepository extends JpaRepository<Song,Long> {
 List<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(String title,String artist);
}
