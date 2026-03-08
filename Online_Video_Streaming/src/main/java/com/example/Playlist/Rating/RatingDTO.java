package com.example.Playlist.Rating;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RatingDTO {
    private String userId;      
    private String playlistId;  
    private LocalDateTime createdAt;  
}
