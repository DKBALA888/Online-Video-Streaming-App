package com.example.Playlist.Video;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")  
public class VideoController {

    @Autowired
    private VideoService videoService;

    @PostMapping("/create")
    public Video createVideo(@RequestBody VideoDTO videoDTO) {
        return videoService.createVideo(videoDTO);
    }
    @PostMapping("/createmodelmapping")
    public Video createBasic(@RequestBody VideoDTO videoDTO) {
        return videoService.createVideo(videoDTO);
    }

    @GetMapping("/get/{id}")
    public Video getVideoById(@PathVariable Long id) {
        return videoService.getVideoById(id);
    }

    @PutMapping("/update/{id}")
    public Video updateVideo(@PathVariable Long id, @RequestBody VideoDTO videoDTO) {
        return videoService.updateVideo(id, videoDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
    }

    
    @GetMapping("/startwith")
    public List<Video> start_1(@RequestParam String playlistName){
        return videoService.start(playlistName);
    }

    @GetMapping("/endwith")
    public List<Video> end(@RequestParam String playlistName){
        return videoService.end(playlistName);
    }

    @GetMapping("/containsdata")
    public List<Video> contains(@RequestParam String playlistName) {
        return videoService.namecontains(playlistName);
    }

    @GetMapping("/iscontainingdata")
    public List<Video> iscontainingname(@RequestParam String playlistName) {
        return videoService.iscontaining(playlistName);
    }

    @GetMapping("/notcontains")
    public List<Video> notcontainsname(@RequestParam String playlistName) {
        return videoService.notcontains(playlistName);
    }

    @GetMapping("/notcontaining")
    public List<Video> notcontainingname(@RequestParam String playlistName){
        return videoService.notcontaining(playlistName);
    }

    @GetMapping("/notlike")
    public List<Video> notlikename(@RequestParam String playlistName) {
        return videoService.notlike(playlistName);
    }
    
    
    
    
    @GetMapping("/and")
    public List<Video> findVideosByPlaylistNameAndCreatedAt(
            @RequestParam String playlistName, 
            @RequestParam String createdAt) {
        return videoService.findVideosByPlaylistNameAndCreatedAt(playlistName, createdAt);
    }

    
    @GetMapping("/or")
    public List<Video> findVideosByPlaylistNameOrCreatedAt(
            @RequestParam String playlistName, 
            @RequestParam String createdAt) {
        return videoService.findVideosByPlaylistNameOrCreatedAt(playlistName, createdAt);
    }
    
    

}
