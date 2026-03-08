package com.example.Playlist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")  
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @GetMapping
    public List<Playlist> getAllPlaylists() {
        return playlistService.getAllPlaylists();
    }

    @GetMapping("/{playlistId}")
    public Playlist getPlaylistById(@PathVariable Long playlistId) {
        return playlistService.getPlaylistById(playlistId);
    }

    @PostMapping
    public Playlist createPlaylist(@RequestBody PlaylistDTO playlistDTO) {
        return playlistService.createPlaylist(playlistDTO);
    }

    @PutMapping("/{playlistId}")
    public Playlist updatePlaylist(@PathVariable Long playlistId, @RequestBody PlaylistDTO playlistDTO) {
        return playlistService.updatePlaylist(playlistId, playlistDTO);
    }

    @DeleteMapping("/{playlistId}")
    public void deletePlaylist(@PathVariable Long playlistId) {
        playlistService.deletePlaylist(playlistId);
    }
}
