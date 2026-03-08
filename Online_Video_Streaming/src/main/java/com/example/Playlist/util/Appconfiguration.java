package com.example.Playlist.util;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class Appconfiguration {
@Bean
public ModelMapper mapper() {
ModelMapper mm = new ModelMapper();

return mm;
}
}