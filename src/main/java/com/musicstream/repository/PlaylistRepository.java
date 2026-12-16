package com.musicstream.repository;
import com.musicstream.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PlaylistRepository extends JpaRepository<Playlist,Long> {}
