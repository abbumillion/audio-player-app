package com.audio.player.service;

import com.audio.player.model.AudioTrack;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import javafx.scene.image.Image;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ApiService {
    private static ApiService instance;
    private final OkHttpClient client;
    private final ObjectMapper objectMapper;
    private static final String BASE_URL = "http://localhost:8080/api";
    
    private ApiService() {
        this.client = new OkHttpClient.Builder()
                .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
                .readTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
                .build();
        this.objectMapper = new ObjectMapper();
    }
    
    public static synchronized ApiService getInstance() {
        if (instance == null) {
            instance = new ApiService();
        }
        return instance;
    }
    
    public CompletableFuture<List<AudioTrack>> searchTracks(String query, int limit) {
        HttpUrl url = HttpUrl.parse(BASE_URL + "/tracks/search").newBuilder()
                .addQueryParameter("query", query)
                .addQueryParameter("limit", String.valueOf(limit))
                .build();
        
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();
        
        return executeTrackRequest(request);
    }
    
    public CompletableFuture<List<AudioTrack>> getTrendingTracks(int limit) {
        HttpUrl url = HttpUrl.parse(BASE_URL + "/tracks/trending").newBuilder()
                .addQueryParameter("limit", String.valueOf(limit))
                .build();
        
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();
        
        return executeTrackRequest(request);
    }
    
    public CompletableFuture<List<AudioTrack>> getTracksByGenre(String genre, int limit) {
        HttpUrl url = HttpUrl.parse(BASE_URL + "/tracks/genre/" + genre).newBuilder()
                .addQueryParameter("limit", String.valueOf(limit))
                .build();
        
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();
        
        return executeTrackRequest(request);
    }
    
    public CompletableFuture<Image> loadAlbumImage(String imageUrl) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                if (imageUrl != null && !imageUrl.isEmpty()) {
                    Request request = new Request.Builder()
                            .url(imageUrl)
                            .get()
                            .build();
                    
                    try (Response response = client.newCall(request).execute()) {
                        if (response.isSuccessful() && response.body() != null) {
                            byte[] bytes = response.body().bytes();
                            return new Image(new ByteArrayInputStream(bytes));
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        });
    }
    
    private CompletableFuture<List<AudioTrack>> executeTrackRequest(Request request) {
        return CompletableFuture.supplyAsync(() -> {
            try (Response response = client.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    String json = response.body().string();
                    List<Map<String, Object>> tracksData = objectMapper.readValue(
                        json, 
                        new TypeReference<List<Map<String, Object>>>() {}
                    );
                    return convertToAudioTracks(tracksData);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new ArrayList<>();
        });
    }
    
    private List<AudioTrack> convertToAudioTracks(List<Map<String, Object>> tracksData) {
        return tracksData.stream()
            .map(this::mapToAudioTrack)
            .collect(Collectors.toList());
    }
    
    private AudioTrack mapToAudioTrack(Map<String, Object> data) {
        AudioTrack track = new AudioTrack();
        track.setId((String) data.get("id"));
        track.setTitle((String) data.get("title"));
        track.setArtist((String) data.get("artist"));
        track.setAlbum((String) data.get("album"));
        track.setDuration((String) data.get("duration"));
        track.setAudioUrl((String) data.get("audioUrl"));
        track.setCoverImageUrl((String) data.get("coverImageUrl"));
        track.setCoverImageSmallUrl((String) data.get("coverImageSmallUrl"));
        track.setCoverImageLargeUrl((String) data.get("coverImageLargeUrl"));
        track.setSource((String) data.get("source"));
        track.setGenre((String) data.get("genre"));
        
        if (data.get("playCount") != null) {
            track.setPlayCount((Integer) data.get("playCount"));
        }
        if (data.get("likes") != null) {
            track.setLikes((Integer) data.get("likes"));
        }
        
        return track;
    }
}
