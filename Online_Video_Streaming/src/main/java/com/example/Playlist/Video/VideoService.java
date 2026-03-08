package com.example.Playlist.Video;

import java.util.List;

public interface VideoService {
    List<Video> getAllVideos();
    Video getVideoById(Long videoId);
    Video createVideo(VideoDTO videoDTO);
    Video updateVideo(Long videoId, VideoDTO videoDTO);
    void deleteVideo(Long videoId);

    
    List<Video> start(String playlistName);
    List<Video> end(String playlistName);
    List<Video> namecontains(String playlistName);
    List<Video> iscontaining(String playlistName);
    List<Video> notcontains(String playlistName);
    List<Video> notcontaining(String playlistName);
    List<Video> notlike(String playlistName);
	List<Video> findVideosByPlaylistNameAndCreatedAt(String playlistName, String createdAt);
	List<Video> findVideosByPlaylistNameOrCreatedAt(String playlistName, String createdAt);
	String createBasic(VideoDTO videoDTO);
}
