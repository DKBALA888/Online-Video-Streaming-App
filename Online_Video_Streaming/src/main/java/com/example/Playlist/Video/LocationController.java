package com.example.Playlist.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @GetMapping("/{location}")
    public String getLocation(@PathVariable String location) {
        return locationService.getLocationDetails(location);
    }
}
