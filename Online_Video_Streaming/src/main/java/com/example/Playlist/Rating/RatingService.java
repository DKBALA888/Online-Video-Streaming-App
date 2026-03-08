package com.example.Playlist.Rating;

import java.util.List;

public interface RatingService {
    List<Rating> getAllRatings();
    Rating getRatingById(Long ratingId);
    Rating createRating(RatingDTO ratingDTO);
    Rating updateRating(Long ratingId, RatingDTO ratingDTO);
    void deleteRating(Long ratingId);
}
