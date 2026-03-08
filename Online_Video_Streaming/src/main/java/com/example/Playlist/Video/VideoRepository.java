package com.example.Playlist.Video;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {

    
    List<Video> findByPlaylistNameStartingWith(String playlistName);
    List<Video> findByPlaylistNameEndingWith(String playlistName);
    List<Video> findByPlaylistNameContains(String playlistName);
    List<Video> findByPlaylistNameIsContaining(String playlistName);
    List<Video> findByPlaylistNameNotContains(String playlistName);
    List<Video> findByPlaylistNameNotContaining(String playlistName);
    List<Video> findByPlaylistNameNotLike(String playlistName);
    
    @Query("SELECT v FROM Video v WHERE v.playlistName LIKE %:playlistName% AND v.createdAt = :createdAt")
    List<Video> findVideosByPlaylistNameAndCreatedAt(String playlistName, String createdAt);

    
    @Query("SELECT v FROM Video v WHERE v.playlistName LIKE %:playlistName% OR v.createdAt = :createdAt")
    List<Video> findVideosByPlaylistNameOrCreatedAt(String playlistName, String createdAt);


}
