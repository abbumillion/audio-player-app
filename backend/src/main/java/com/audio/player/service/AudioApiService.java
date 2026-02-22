package com.audio.player.service;

import com.audio.player.model.AudioTrack;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.beans.factory.annotation.Value;
import jakarta.annotation.PostConstruct;
import java.util.*;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AudioApiService {
    private static final Logger log = LoggerFactory.getLogger(AudioApiService.class);
    private final WebClient webClient;
    private final Random random = new Random();
    
    @Value("${jamendo.client.id:3e032f0e}")
    private String jamendoClientId;
    
    private static final String JAMENDO_API = "https://api.jamendo.com/v3.0";
    
    public AudioApiService() {
        this.webClient = WebClient.builder()
                .baseUrl(JAMENDO_API)
                .build();
    }
    
    @PostConstruct
    public void init() {
        log.info("AudioApiService initialized");
    }
    
    @Cacheable(value = "searchCache", key = "#query + #limit")
    public List<AudioTrack> searchTracks(String query, int limit) {
        log.info("Searching for: {} with limit {}", query, limit);
        
        try {
            List<AudioTrack> tracks = searchJamendo(query, limit);
            if (tracks != null && !tracks.isEmpty()) {
                return tracks;
            }
        } catch (Exception e) {
            log.error("Error searching Jamendo: {}", e.getMessage());
        }
        
        // Always return mock data if API fails
        return generateMockTracks(query, limit);
    }
    
    @Cacheable(value = "trendingCache", key = "#limit")
    public List<AudioTrack> getTrendingTracks(int limit) {
        log.info("Getting trending tracks with limit {}", limit);
        
        try {
            List<AudioTrack> tracks = getJamendoPopular(limit);
            if (tracks != null && !tracks.isEmpty()) {
                return tracks;
            }
        } catch (Exception e) {
            log.error("Error getting trending: {}", e.getMessage());
        }
        
        // Always return mock data if API fails
        return generateMockTracks("trending", limit);
    }
    
    @Cacheable(value = "genreCache", key = "#genre + #limit")
    public List<AudioTrack> getTracksByGenre(String genre, int limit) {
        log.info("Getting {} tracks with limit {}", genre, limit);
        
        try {
            List<AudioTrack> tracks = searchJamendoByGenre(genre, limit);
            if (tracks != null && !tracks.isEmpty()) {
                return tracks;
            }
        } catch (Exception e) {
            log.error("Error getting genre tracks: {}", e.getMessage());
        }
        
        // Always return mock data if API fails
        return generateMockTracks(genre, limit);
    }
    
    private List<AudioTrack> searchJamendo(String query, int limit) {
        try {
            Map response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/tracks/")
                            .queryParam("client_id", jamendoClientId)
                            .queryParam("format", "json")
                            .queryParam("limit", limit)
                            .queryParam("namesearch", query)
                            .queryParam("include", "musicinfo+album+artist")
                            .queryParam("imagesize", "300")
                            .build())
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
            
            return parseJamendoResponse(response);
        } catch (Exception e) {
            log.error("Error in searchJamendo: {}", e.getMessage());
            return null;
        }
    }
    
    private List<AudioTrack> searchJamendoByGenre(String genre, int limit) {
        try {
            Map response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/tracks/")
                            .queryParam("client_id", jamendoClientId)
                            .queryParam("format", "json")
                            .queryParam("limit", limit)
                            .queryParam("tags", genre)
                            .queryParam("include", "musicinfo+album+artist")
                            .queryParam("imagesize", "300")
                            .build())
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
            
            return parseJamendoResponse(response);
        } catch (Exception e) {
            log.error("Error in searchJamendoByGenre: {}", e.getMessage());
            return null;
        }
    }
    
    private List<AudioTrack> getJamendoPopular(int limit) {
        try {
            Map response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/tracks/")
                            .queryParam("client_id", jamendoClientId)
                            .queryParam("format", "json")
                            .queryParam("limit", limit)
                            .queryParam("order", "popularity_total")
                            .queryParam("include", "musicinfo+album+artist")
                            .queryParam("imagesize", "300")
                            .build())
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
            
            return parseJamendoResponse(response);
        } catch (Exception e) {
            log.error("Error in getJamendoPopular: {}", e.getMessage());
            return null;
        }
    }
    
    private List<AudioTrack> parseJamendoResponse(Map response) {
        List<AudioTrack> tracks = new ArrayList<>();
        
        try {
            if (response != null && response.containsKey("results")) {
                List results = (List) response.get("results");
                
                for (Object obj : results) {
                    Map item = (Map) obj;
                    
                    Map artist = (Map) item.get("artist");
                    Map album = (Map) item.get("album");
                    
                    String artistName = artist != null ? (String) artist.get("name") : "Unknown Artist";
                    String albumName = album != null ? (String) album.get("name") : "Unknown Album";
                    
                    AudioTrack track = AudioTrack.builder()
                            .id("jamendo_" + item.get("id"))
                            .title((String) item.get("name"))
                            .artist(artistName)
                            .album(albumName)
                            .duration(formatDuration((Integer) item.get("duration")))
                            .audioUrl((String) item.get("audio"))
                            .coverImageUrl((String) item.get("image"))
                            .coverImageSmallUrl((String) item.get("image_small"))
                            .coverImageLargeUrl((String) item.get("image_large"))
                            .source("Jamendo")
                            .genre(extractGenre(item))
                            .playCount(1000 + random.nextInt(9000))
                            .likes(100 + random.nextInt(500))
                            .build();
                    
                    tracks.add(track);
                }
            }
        } catch (Exception e) {
            log.error("Error parsing Jamendo response: {}", e.getMessage());
        }
        
        return tracks;
    }
    
    private List<AudioTrack> generateMockTracks(String query, int limit) {
        List<AudioTrack> tracks = new ArrayList<>();
        String[] genres = {"Rock", "Pop", "Jazz", "Electronic", "Classical", "Hip Hop", "R&B", "Country", "Blues", "Reggae"};
        String[] artists = {"The Samples", "Audio Collective", "Sound Explorers", "Digital Orchestra", "Beat Makers", "Rhythm Kings", "Melody Masters", "Bass Heroes"};
        String[] prefixes = {"Amazing", "Beautiful", "Crazy", "Dark", "Electric", "Funky", "Groovy", "Happy", "Incredible", "Joyful"};
        String[] suffixes = {"Dream", "Night", "Day", "Life", "Love", "Peace", "Soul", "Spirit", "Time", "World"};
        
        // Sample audio URLs that actually work (SoundHelix demo tracks)
        String[] sampleAudioUrls = {
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-5.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-6.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-7.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-8.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-9.mp3",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-10.mp3"
        };
        
        for (int i = 0; i < limit; i++) {
            String genre = genres[random.nextInt(genres.length)];
            String artist = artists[random.nextInt(artists.length)];
            String prefix = prefixes[random.nextInt(prefixes.length)];
            String suffix = suffixes[random.nextInt(suffixes.length)];
            
            String title;
            if (query.equals("trending")) {
                title = prefix + " " + suffix;
            } else {
                title = query + " " + prefix + " " + suffix;
            }
            
            int durationSeconds = 180 + random.nextInt(180); // 3-6 minutes
            String duration = String.format("%d:%02d", durationSeconds / 60, durationSeconds % 60);
            
            AudioTrack track = AudioTrack.builder()
                    .id("mock_" + UUID.randomUUID().toString())
                    .title(title)
                    .artist(artist)
                    .album("Greatest " + genre + " Hits Vol." + (random.nextInt(10) + 1))
                    .duration(duration)
                    .audioUrl(sampleAudioUrls[random.nextInt(sampleAudioUrls.length)])
                    .coverImageUrl("https://picsum.photos/300/300?random=" + (i + 100))
                    .coverImageSmallUrl("https://picsum.photos/100/100?random=" + (i + 100))
                    .coverImageLargeUrl("https://picsum.photos/500/500?random=" + (i + 100))
                    .source("Mock")
                    .genre(genre)
                    .playCount(1000 + random.nextInt(9000))
                    .likes(100 + random.nextInt(500))
                    .createdAt(LocalDateTime.now().minusDays(random.nextInt(365)))
                    .build();
            
            tracks.add(track);
        }
        
        log.info("Generated {} mock tracks for query: {}", tracks.size(), query);
        return tracks;
    }
    
    private String extractGenre(Map item) {
        Map musicInfo = (Map) item.get("musicinfo");
        if (musicInfo != null && musicInfo.containsKey("tags")) {
            Map tags = (Map) musicInfo.get("tags");
            if (tags != null && tags.containsKey("genre")) {
                List genres = (List) tags.get("genre");
                if (!genres.isEmpty()) {
                    return (String) genres.get(0);
                }
            }
        }
        return "Unknown";
    }
    
    private String formatDuration(int seconds) {
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        return String.format("%d:%02d", minutes, remainingSeconds);
    }
}
