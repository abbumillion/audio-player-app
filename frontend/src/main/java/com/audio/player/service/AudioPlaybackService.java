package com.audio.player.service;

import com.audio.player.model.AudioTrack;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import java.util.*;

public class AudioPlaybackService {
    private static AudioPlaybackService instance;
    
    private MediaPlayer mediaPlayer;
    private final ObservableList<AudioTrack> playlist = FXCollections.observableArrayList();
    private final IntegerProperty currentTrackIndex = new SimpleIntegerProperty(-1);
    private final BooleanProperty playing = new SimpleBooleanProperty(false);
    private final DoubleProperty volume = new SimpleDoubleProperty(0.7);
    private final DoubleProperty progress = new SimpleDoubleProperty(0);
    private final StringProperty currentTime = new SimpleStringProperty("0:00");
    private final StringProperty totalTime = new SimpleStringProperty("0:00");
    private final BooleanProperty repeat = new SimpleBooleanProperty(false);
    private final BooleanProperty shuffle = new SimpleBooleanProperty(false);
    private final ObjectProperty<AudioTrack> currentTrack = new SimpleObjectProperty<>();
    
    private List<AudioTrack> originalPlaylist = new ArrayList<>();
    private final Random random = new Random();
    
    private AudioPlaybackService() {}
    
    public static synchronized AudioPlaybackService getInstance() {
        if (instance == null) {
            instance = new AudioPlaybackService();
        }
        return instance;
    }
    
    public void loadTrack(AudioTrack track) {
        stop();
        
        try {
            Media media = new Media(track.getAudioUrl());
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setVolume(volume.get());
            
            mediaPlayer.currentTimeProperty().addListener((obs, old, newVal) -> {
                updateProgress(newVal);
            });
            
            mediaPlayer.setOnReady(() -> {
                totalTime.set(formatDuration(mediaPlayer.getTotalDuration()));
                currentTrack.set(track);
            });
            
            mediaPlayer.setOnEndOfMedia(() -> {
                if (repeat.get()) {
                    mediaPlayer.seek(Duration.ZERO);
                    mediaPlayer.play();
                } else {
                    next();
                }
            });
            
            play();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void play() {
        if (mediaPlayer != null) {
            mediaPlayer.play();
            playing.set(true);
            if (currentTrack.get() != null) {
                currentTrack.get().setPlaying(true);
            }
        }
    }
    
    public void pause() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            playing.set(false);
            if (currentTrack.get() != null) {
                currentTrack.get().setPlaying(false);
            }
        }
    }
    
    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            playing.set(false);
            if (currentTrack.get() != null) {
                currentTrack.get().setPlaying(false);
            }
        }
    }
    
    public void next() {
        if (playlist.isEmpty()) return;
        
        int nextIndex;
        if (shuffle.get()) {
            nextIndex = random.nextInt(playlist.size());
            while (nextIndex == currentTrackIndex.get() && playlist.size() > 1) {
                nextIndex = random.nextInt(playlist.size());
            }
        } else {
            nextIndex = (currentTrackIndex.get() + 1) % playlist.size();
        }
        
        playTrackAtIndex(nextIndex);
    }
    
    public void previous() {
        if (playlist.isEmpty()) return;
        
        int prevIndex;
        if (shuffle.get()) {
            prevIndex = random.nextInt(playlist.size());
        } else {
            prevIndex = (currentTrackIndex.get() - 1 + playlist.size()) % playlist.size();
        }
        
        playTrackAtIndex(prevIndex);
    }
    
    private void playTrackAtIndex(int index) {
        if (index >= 0 && index < playlist.size()) {
            if (currentTrackIndex.get() >= 0 && currentTrackIndex.get() < playlist.size()) {
                playlist.get(currentTrackIndex.get()).setPlaying(false);
            }
            
            currentTrackIndex.set(index);
            AudioTrack track = playlist.get(index);
            loadTrack(track);
        }
    }
    
    public void seek(double value) {
        if (mediaPlayer != null && mediaPlayer.getTotalDuration() != null) {
            Duration seekTime = mediaPlayer.getTotalDuration().multiply(value);
            mediaPlayer.seek(seekTime);
        }
    }
    
    public void setVolume(double volume) {
        this.volume.set(volume);
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(volume);
        }
    }
    
    public void addToPlaylist(AudioTrack track) {
        playlist.add(track);
        if (!shuffle.get()) {
            originalPlaylist.add(track);
        }
    }
    
    public void addAllToPlaylist(List<AudioTrack> tracks) {
        playlist.addAll(tracks);
        if (!shuffle.get()) {
            originalPlaylist.addAll(tracks);
        }
    }
    
    public void clearPlaylist() {
        playlist.clear();
        originalPlaylist.clear();
        stop();
    }
    
    public void removeFromPlaylist(AudioTrack track) {
        playlist.remove(track);
        originalPlaylist.remove(track);
    }
    
    public void toggleShuffle() {
        shuffle.set(!shuffle.get());
        if (shuffle.get()) {
            List<AudioTrack> shuffled = new ArrayList<>(playlist);
            Collections.shuffle(shuffled);
            playlist.setAll(shuffled);
        } else {
            playlist.setAll(originalPlaylist);
        }
    }
    
    private void updateProgress(Duration current) {
        if (mediaPlayer != null && mediaPlayer.getTotalDuration() != null) {
            double progressValue = current.toSeconds() / mediaPlayer.getTotalDuration().toSeconds();
            progress.set(progressValue);
            currentTime.set(formatDuration(current));
        }
    }
    
    private String formatDuration(Duration duration) {
        if (duration == null || duration.equals(Duration.UNKNOWN)) {
            return "0:00";
        }
        int minutes = (int) duration.toMinutes();
        int seconds = (int) (duration.toSeconds() % 60);
        return String.format("%d:%02d", minutes, seconds);
    }
    
    // Properties for binding
    public ObservableList<AudioTrack> getPlaylist() { return playlist; }
    public IntegerProperty currentTrackIndexProperty() { return currentTrackIndex; }
    public BooleanProperty playingProperty() { return playing; }
    public DoubleProperty volumeProperty() { return volume; }
    public DoubleProperty progressProperty() { return progress; }
    public StringProperty currentTimeProperty() { return currentTime; }
    public StringProperty totalTimeProperty() { return totalTime; }
    public BooleanProperty repeatProperty() { return repeat; }
    public BooleanProperty shuffleProperty() { return shuffle; }
    public ObjectProperty<AudioTrack> currentTrackProperty() { return currentTrack; }
    
    public boolean isPlaying() { return playing.get(); }
    public AudioTrack getCurrentTrack() { return currentTrack.get(); }
}
