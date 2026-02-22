package com.audio.player.model;

import javafx.beans.property.*;
import javafx.scene.image.Image;
import java.time.LocalDateTime;
import java.util.List;

public class AudioTrack {
    private final StringProperty id = new SimpleStringProperty();
    private final StringProperty title = new SimpleStringProperty();
    private final StringProperty artist = new SimpleStringProperty();
    private final StringProperty album = new SimpleStringProperty();
    private final StringProperty duration = new SimpleStringProperty();
    private final StringProperty audioUrl = new SimpleStringProperty();
    private final StringProperty coverImageUrl = new SimpleStringProperty();
    private final StringProperty coverImageSmallUrl = new SimpleStringProperty();
    private final StringProperty coverImageLargeUrl = new SimpleStringProperty();
    private final StringProperty source = new SimpleStringProperty();
    private final StringProperty genre = new SimpleStringProperty();
    private final IntegerProperty year = new SimpleIntegerProperty();
    private final IntegerProperty bpm = new SimpleIntegerProperty();
    private final IntegerProperty playCount = new SimpleIntegerProperty();
    private final IntegerProperty likes = new SimpleIntegerProperty();
    private final BooleanProperty playing = new SimpleBooleanProperty(false);
    private final BooleanProperty selected = new SimpleBooleanProperty(false);
    private final ObjectProperty<LocalDateTime> createdAt = new SimpleObjectProperty<>();
    private final ObjectProperty<Image> albumArt = new SimpleObjectProperty<>();
    private List<String> tags;
    
    public String getId() { return id.get(); }
    public void setId(String id) { this.id.set(id); }
    public StringProperty idProperty() { return id; }
    
    public String getTitle() { return title.get(); }
    public void setTitle(String title) { this.title.set(title); }
    public StringProperty titleProperty() { return title; }
    
    public String getArtist() { return artist.get(); }
    public void setArtist(String artist) { this.artist.set(artist); }
    public StringProperty artistProperty() { return artist; }
    
    public String getAlbum() { return album.get(); }
    public void setAlbum(String album) { this.album.set(album); }
    public StringProperty albumProperty() { return album; }
    
    public String getDuration() { return duration.get(); }
    public void setDuration(String duration) { this.duration.set(duration); }
    public StringProperty durationProperty() { return duration; }
    
    public String getAudioUrl() { return audioUrl.get(); }
    public void setAudioUrl(String audioUrl) { this.audioUrl.set(audioUrl); }
    public StringProperty audioUrlProperty() { return audioUrl; }
    
    public String getCoverImageUrl() { return coverImageUrl.get(); }
    public void setCoverImageUrl(String url) { this.coverImageUrl.set(url); }
    public StringProperty coverImageUrlProperty() { return coverImageUrl; }
    
    public String getCoverImageSmallUrl() { return coverImageSmallUrl.get(); }
    public void setCoverImageSmallUrl(String url) { this.coverImageSmallUrl.set(url); }
    public StringProperty coverImageSmallUrlProperty() { return coverImageSmallUrl; }
    
    public String getCoverImageLargeUrl() { return coverImageLargeUrl.get(); }
    public void setCoverImageLargeUrl(String url) { this.coverImageLargeUrl.set(url); }
    public StringProperty coverImageLargeUrlProperty() { return coverImageLargeUrl; }
    
    public String getSource() { return source.get(); }
    public void setSource(String source) { this.source.set(source); }
    public StringProperty sourceProperty() { return source; }
    
    public String getGenre() { return genre.get(); }
    public void setGenre(String genre) { this.genre.set(genre); }
    public StringProperty genreProperty() { return genre; }
    
    public int getYear() { return year.get(); }
    public void setYear(int year) { this.year.set(year); }
    public IntegerProperty yearProperty() { return year; }
    
    public int getBpm() { return bpm.get(); }
    public void setBpm(int bpm) { this.bpm.set(bpm); }
    public IntegerProperty bpmProperty() { return bpm; }
    
    public int getPlayCount() { return playCount.get(); }
    public void setPlayCount(int count) { this.playCount.set(count); }
    public IntegerProperty playCountProperty() { return playCount; }
    
    public int getLikes() { return likes.get(); }
    public void setLikes(int likes) { this.likes.set(likes); }
    public IntegerProperty likesProperty() { return likes; }
    
    public boolean isPlaying() { return playing.get(); }
    public void setPlaying(boolean playing) { this.playing.set(playing); }
    public BooleanProperty playingProperty() { return playing; }
    
    public boolean isSelected() { return selected.get(); }
    public void setSelected(boolean selected) { this.selected.set(selected); }
    public BooleanProperty selectedProperty() { return selected; }
    
    public LocalDateTime getCreatedAt() { return createdAt.get(); }
    public void setCreatedAt(LocalDateTime date) { this.createdAt.set(date); }
    public ObjectProperty<LocalDateTime> createdAtProperty() { return createdAt; }
    
    public Image getAlbumArt() { return albumArt.get(); }
    public void setAlbumArt(Image image) { this.albumArt.set(image); }
    public ObjectProperty<Image> albumArtProperty() { return albumArt; }
    
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
}
