package com.musicstream.entity;
import jakarta.persistence.*;
import java.util.*;
@Entity
@Table(name="playlists")
public class Playlist {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String ownerEmail;
 @ManyToMany
 @JoinTable(name="playlist_songs", joinColumns=@JoinColumn(name="playlist_id"), inverseJoinColumns=@JoinColumn(name="song_id"))
 private List<Song> songs = new ArrayList<>();
 public Playlist() {}
 public Playlist(String name,String ownerEmail){this.name=name;this.ownerEmail=ownerEmail;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getOwnerEmail(){return ownerEmail;} public void setOwnerEmail(String v){ownerEmail=v;}
 public List<Song> getSongs(){return songs;}
}
