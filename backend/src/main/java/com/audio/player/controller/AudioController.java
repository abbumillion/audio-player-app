package com.audio.player.controller;

import com.audio.player.model.AudioTrack;
import com.audio.player.service.AudioService;
import com.audio.player.service.AudioApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AudioController {
    
    @Autowired
    private AudioService audioService;
    
    @Autowired
    private AudioApiService audioApiService;
    
    @GetMapping("/tracks/search")
    public ResponseEntity<List<AudioTrack>> searchTracks(
            @RequestParam String query,
            @RequestParam(defaultValue = "20") int limit) {
        List<AudioTrack> tracks = audioApiService.searchTracks(query, limit);
        return ResponseEntity.ok(tracks);
    }
    
    @GetMapping("/tracks/trending")
    public ResponseEntity<List<AudioTrack>> getTrendingTracks(
            @RequestParam(defaultValue = "20") int limit) {
        List<AudioTrack> tracks = audioApiService.getTrendingTracks(limit);
        return ResponseEntity.ok(tracks);
    }
    
    @GetMapping("/tracks/genre/{genre}")
    public ResponseEntity<List<AudioTrack>> getTracksByGenre(
            @PathVariable String genre,
            @RequestParam(defaultValue = "20") int limit) {
        List<AudioTrack> tracks = audioApiService.getTracksByGenre(genre, limit);
        return ResponseEntity.ok(tracks);
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Backend is running!");
    }
}
