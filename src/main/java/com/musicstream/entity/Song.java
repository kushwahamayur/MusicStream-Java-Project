package com.musicstream.entity;
import jakarta.persistence.*;
@Entity
@Table(name="songs")
public class Song {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 private String artist;
 private String genre;
 private String album;
 @Column(name="file_name", nullable=false) private String fileName;
 public Song() {}
 public Song(String title,String artist,String genre,String album,String fileName){this.title=title;this.artist=artist;this.genre=genre;this.album=album;this.fileName=fileName;}
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getArtist(){return artist;} public void setArtist(String v){artist=v;}
 public String getGenre(){return genre;} public void setGenre(String v){genre=v;}
 public String getAlbum(){return album;} public void setAlbum(String v){album=v;}
 public String getFileName(){return fileName;} public void setFileName(String v){fileName=v;}
}
