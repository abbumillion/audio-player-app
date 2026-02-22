package com.audio.player.service;

import com.audio.player.model.AudioTrack;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class AudioService {
    private final List<AudioTrack> playlist = new CopyOnWriteArrayList<>();
    private final List<AudioTrack> library = new CopyOnWriteArrayList<>();
    private int currentTrackIndex = -1;
    
    public List<AudioTrack> getAllTracks() {
        return new ArrayList<>(library);
    }
    
    public AudioTrack addTrack(AudioTrack track) {
        if (track.getId() == null) {
            track.setId(UUID.randomUUID().toString());
        }
        library.add(track);
        return track;
    }
    
    public void addTracks(List<AudioTrack> tracks) {
        tracks.forEach(track -> {
            if (track.getId() == null) {
                track.setId(UUID.randomUUID().toString());
            }
        });
        library.addAll(tracks);
    }
    
    public boolean removeTrack(String id) {
        return library.removeIf(track -> track.getId().equals(id));
    }
    
    public void addToPlaylist(String trackId) {
        library.stream()
            .filter(t -> t.getId().equals(trackId))
            .findFirst()
            .ifPresent(playlist::add);
    }
    
    public void addAllToPlaylist(List<String> trackIds) {
        library.stream()
            .filter(t -> trackIds.contains(t.getId()))
            .forEach(playlist::add);
    }
    
    public List<AudioTrack> getPlaylist() {
        return new ArrayList<>(playlist);
    }
    
    public void clearPlaylist() {
        playlist.clear();
        currentTrackIndex = -1;
    }
    
    public AudioTrack getCurrentTrack() {
        if (currentTrackIndex >= 0 && currentTrackIndex < playlist.size()) {
            return playlist.get(currentTrackIndex);
        }
        return null;
    }
    
    public AudioTrack nextTrack() {
        if (playlist.isEmpty()) return null;
        currentTrackIndex = (currentTrackIndex + 1) % playlist.size();
        return playlist.get(currentTrackIndex);
    }
    
    public AudioTrack previousTrack() {
        if (playlist.isEmpty()) return null;
        currentTrackIndex = (currentTrackIndex - 1 + playlist.size()) % playlist.size();
        return playlist.get(currentTrackIndex);
    }
    
    public void setCurrentTrackIndex(int index) {
        if (index >= 0 && index < playlist.size()) {
            currentTrackIndex = index;
        }
    }
}