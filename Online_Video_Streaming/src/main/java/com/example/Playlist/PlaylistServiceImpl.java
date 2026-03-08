package com.example.Playlist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistServiceImpl implements PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Override
    public List<Playlist> getAllPlaylists() {
        return playlistRepository.findAll();
    }

    @Override
    public Playlist getPlaylistById(Long playlistId) {
        return playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
    }

    @Override
    public Playlist createPlaylist(PlaylistDTO playlistDTO) {
        Playlist playlist = new Playlist();
        playlist.setVideoId(playlistDTO.getVideoId());  
        return playlistRepository.save(playlist);
    }

    @Override
    public Playlist updatePlaylist(Long playlistId, PlaylistDTO playlistDTO) {
        Optional<Playlist> existingPlaylist = playlistRepository.findById(playlistId);
        if (existingPlaylist.isPresent()) {
            Playlist playlist = existingPlaylist.get();
            playlist.setVideoId(playlistDTO.getVideoId());  
            return playlistRepository.save(playlist);
        } else {
            throw new RuntimeException("Playlist not found");
        }
    }

    @Override
    public void deletePlaylist(Long playlistId) {
        playlistRepository.deleteById(playlistId);
    }
}
