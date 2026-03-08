package com.example.Playlist;

import java.util.List;

public interface PlaylistService {
    List<Playlist> getAllPlaylists();
    Playlist getPlaylistById(Long playlistId);
    Playlist createPlaylist(PlaylistDTO playlistDTO);
    Playlist updatePlaylist(Long playlistId, PlaylistDTO playlistDTO);
    void deletePlaylist(Long playlistId);
}
