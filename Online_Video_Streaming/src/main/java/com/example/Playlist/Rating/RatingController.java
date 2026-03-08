package com.example.Playlist.Rating;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")  
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @GetMapping
    public List<Rating> getAllRatings() {
        return ratingService.getAllRatings();
    }

    @GetMapping("/{ratingId}")
    public Rating getRatingById(@PathVariable Long ratingId) {
        return ratingService.getRatingById(ratingId);
    }

    @PostMapping
    public Rating createRating(@RequestBody RatingDTO ratingDTO) {
        return ratingService.createRating(ratingDTO);
    }

    @PutMapping("/{ratingId}")
    public Rating updateRating(@PathVariable Long ratingId, @RequestBody RatingDTO ratingDTO) {
        return ratingService.updateRating(ratingId, ratingDTO);
    }

    @DeleteMapping("/{ratingId}")
    public void deleteRating(@PathVariable Long ratingId) {
        ratingService.deleteRating(ratingId);
    }
}
