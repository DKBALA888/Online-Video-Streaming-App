package com.example.Playlist.Video;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LocationService {

    @Value("${mapbox.api.key}")
    private String apiKey;

    private static final String MAPBOX_PLACES_API_URL = "https://api.mapbox.com/geocoding/v5/mapbox.places/%s.json?access_token=%s";

    public String getLocationDetails(String locationName) {
        String url = String.format(MAPBOX_PLACES_API_URL, locationName, apiKey);
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, String.class);
    }
}
