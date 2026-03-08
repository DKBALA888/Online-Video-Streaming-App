package com.example.Playlist.Video;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
@Slf4j
@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository videoRepository;
    
    @Autowired    
    private ModelMapper mm;
    @Override
    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    @Override
    public Video getVideoById(Long videoId) {
        return videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video record not found"));
    }

    @Override
    public Video createVideo(VideoDTO videoDTO) {
        Video video = new Video();
        video.setPlaylistId(videoDTO.getPlaylistId());
        video.setUserId(videoDTO.getUserId());
        video.setPlaylistName(videoDTO.getPlaylistName());
        video.setCreatedAt(videoDTO.getCreatedAt());
        return videoRepository.save(video);
    }

    @Override
    public Video updateVideo(Long videoId, VideoDTO videoDTO) {
        Optional<Video> existingVideo = videoRepository.findById(videoId);
        if (existingVideo.isPresent()) {
            Video video = existingVideo.get();
            video.setPlaylistId(videoDTO.getPlaylistId());
            video.setUserId(videoDTO.getUserId());
            video.setPlaylistName(videoDTO.getPlaylistName());
            video.setCreatedAt(videoDTO.getCreatedAt());
            return videoRepository.save(video);
        } else {
            throw new RuntimeException("Video record not found");
        }
    }

    @Override
    public void deleteVideo(Long videoId) {
        videoRepository.deleteById(videoId);
    }

    

    @Override
    public List<Video> start(String playlistName) {
        return videoRepository.findByPlaylistNameStartingWith(playlistName);
    }

    @Override
    public List<Video> end(String playlistName) {
        return videoRepository.findByPlaylistNameEndingWith(playlistName);
    }

    @Override
    public List<Video> namecontains(String playlistName) {
        return videoRepository.findByPlaylistNameContains(playlistName);
    }

    @Override
    public List<Video> iscontaining(String playlistName) {
        return videoRepository.findByPlaylistNameIsContaining(playlistName);
    }

    @Override
    public List<Video> notcontains(String playlistName) {
        return videoRepository.findByPlaylistNameNotContains(playlistName);
    }

    @Override
    public List<Video> notcontaining(String playlistName) {
        return videoRepository.findByPlaylistNameNotContaining(playlistName);
    }

    @Override
    public List<Video> notlike(String playlistName) {
        return videoRepository.findByPlaylistNameNotLike(playlistName);
    }
    
    
    @Override
    public List<Video> findVideosByPlaylistNameAndCreatedAt(String playlistName, String createdAt) {
        return videoRepository.findVideosByPlaylistNameAndCreatedAt(playlistName, createdAt);
    }

    @Override
    public List<Video> findVideosByPlaylistNameOrCreatedAt(String playlistName, String createdAt) {
        return videoRepository.findVideosByPlaylistNameOrCreatedAt(playlistName, createdAt);
    }
    
    


    @Override
    public String createBasic(VideoDTO videoDTO) {
    Video table1 = mm.map(videoDTO, Video.class);

    
    log.info("saved data in create api");
    videoRepository.save(table1);
    return "Data stored successfully";
    }

    
    
    
}
