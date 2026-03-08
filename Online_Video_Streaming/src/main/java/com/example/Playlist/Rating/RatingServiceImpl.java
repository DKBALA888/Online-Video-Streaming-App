package com.example.Playlist.Rating;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    @Override
    public List<Rating> getAllRatings() {
        return ratingRepository.findAll();
    }

    @Override
    public Rating getRatingById(Long ratingId) {
        return ratingRepository.findById(ratingId)
                .orElseThrow(() -> new RuntimeException("Rating record not found"));
    }

    @Override
    public Rating createRating(RatingDTO ratingDTO) {
        Rating rating = new Rating();
        rating.setUserId(ratingDTO.getUserId());
        rating.setPlaylistId(ratingDTO.getPlaylistId());
        rating.setCreatedAt(ratingDTO.getCreatedAt() != null ? ratingDTO.getCreatedAt() : LocalDateTime.now());
        return ratingRepository.save(rating);
    }

    @Override
    public Rating updateRating(Long ratingId, RatingDTO ratingDTO) {
        Optional<Rating> existingRating = ratingRepository.findById(ratingId);
        if (existingRating.isPresent()) {
            Rating rating = existingRating.get();
            rating.setUserId(ratingDTO.getUserId());
            rating.setPlaylistId(ratingDTO.getPlaylistId());
            rating.setCreatedAt(ratingDTO.getCreatedAt());
            return ratingRepository.save(rating);
        } else {
            throw new RuntimeException("Rating record not found");
        }
    }

    @Override
    public void deleteRating(Long ratingId) {
        ratingRepository.deleteById(ratingId);
    }
}
