package com.audio.player.ui;

import com.audio.player.model.AudioTrack;
import com.audio.player.service.ApiService;
import com.audio.player.service.AudioPlaybackService;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.List;

public class MainView extends BorderPane {
    
    private final ApiService apiService = ApiService.getInstance();
    private final AudioPlaybackService playbackService = AudioPlaybackService.getInstance();
    
    private TextField searchField;
    private ListView<AudioTrack> searchResultsList;
    private ListView<AudioTrack> playlistView;
    private ImageView albumArtView;
    private Label currentTrackLabel;
    private Label currentArtistLabel;
    private Slider progressSlider;
    private Slider volumeSlider;
    private Label timeLabel;
    private Label totalTimeLabel;
    private Button playPauseButton;
    private ComboBox<String> genreComboBox;
    
    public MainView() {
        initializeUI();
        setupBindings();
        loadTrendingTracks();
    }
    
    private void initializeUI() {
        // Left Sidebar
        VBox sidebar = createSidebar();
        sidebar.setPrefWidth(250);
        sidebar.getStyleClass().add("sidebar");
        
        // Center Content
        VBox centerContent = createCenterContent();
        centerContent.getStyleClass().add("content-area");
        
        // Right Panel (Playlist)
        VBox rightPanel = createRightPanel();
        rightPanel.setPrefWidth(300);
        rightPanel.getStyleClass().add("sidebar");
        
        // Bottom Player Controls
        HBox playerControls = createPlayerControls();
        playerControls.getStyleClass().add("player-controls");
        
        setLeft(sidebar);
        setCenter(centerContent);
        setRight(rightPanel);
        setBottom(playerControls);
    }
    
    private VBox createSidebar() {
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        
        // Logo/Title
        Label title = new Label("🎵 Audio Player");
        title.getStyleClass().add("header-label");
        
        // Search Section
        Label searchLabel = new Label("SEARCH");
        searchLabel.getStyleClass().add("section-label");
        
        searchField = new TextField();
        searchField.setPromptText("Search songs, artists...");
        searchField.getStyleClass().add("search-box");
        searchField.setOnAction(e -> searchTracks());
        
        Button searchButton = new Button("🔍 Search");
        searchButton.getStyleClass().add("action-button");
        searchButton.setOnAction(e -> searchTracks());
        
        // Genre Section
        Label genreLabel = new Label("GENRES");
        genreLabel.getStyleClass().add("section-label");
        
        genreComboBox = new ComboBox<>();
        genreComboBox.getItems().addAll(
            "Rock", "Pop", "Jazz", "Electronic", 
            "Classical", "Hip Hop", "R&B", "Country"
        );
        genreComboBox.setPromptText("Select genre");
        genreComboBox.getStyleClass().add("search-box");
        genreComboBox.setOnAction(e -> {
            String genre = genreComboBox.getValue();
            if (genre != null) {
                loadGenreTracks(genre);
            }
        });
        
        Button trendingButton = new Button("📈 Trending");
        trendingButton.getStyleClass().add("secondary-button");
        trendingButton.setMaxWidth(Double.MAX_VALUE);
        trendingButton.setOnAction(e -> loadTrendingTracks());
        
        sidebar.getChildren().addAll(
            title,
            searchLabel,
            searchField,
            searchButton,
            genreLabel,
            genreComboBox,
            trendingButton
        );
        
        return sidebar;
    }
    
    private VBox createCenterContent() {
        VBox content = new VBox(15);
        content.setPadding(new Insets(20));
        
        Label resultsLabel = new Label("Search Results");
        resultsLabel.getStyleClass().add("header-label");
        
        searchResultsList = new ListView<>();
        searchResultsList.getStyleClass().add("playlist-view");
        searchResultsList.setCellFactory(lv -> new TrackCell());
        searchResultsList.setPrefHeight(400);
        
        // Album Art Display
        albumArtView = new ImageView();
        albumArtView.setFitWidth(300);
        albumArtView.setFitHeight(300);
        albumArtView.setPreserveRatio(true);
        albumArtView.getStyleClass().add("album-art-display");
        
        StackPane albumArtContainer = new StackPane(albumArtView);
        albumArtContainer.setAlignment(Pos.CENTER);
        albumArtContainer.setPadding(new Insets(20));
        
        Rectangle clip = new Rectangle(300, 300);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        albumArtView.setClip(clip);
        
        content.getChildren().addAll(resultsLabel, searchResultsList, albumArtContainer);
        return content;
    }
    
    private VBox createRightPanel() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        
        Label playlistLabel = new Label("PLAYLIST");
        playlistLabel.getStyleClass().add("header-label");
        
        playlistView = new ListView<>();
        playlistView.getStyleClass().add("playlist-view");
        playlistView.setCellFactory(lv -> new PlaylistCell());
        playlistView.setPrefHeight(500);
        
        Button clearPlaylistBtn = new Button("🗑️ Clear Playlist");
        clearPlaylistBtn.getStyleClass().add("secondary-button");
        clearPlaylistBtn.setMaxWidth(Double.MAX_VALUE);
        clearPlaylistBtn.setOnAction(e -> {
            playbackService.clearPlaylist();
            playlistView.setItems(null);
        });
        
        panel.getChildren().addAll(playlistLabel, playlistView, clearPlaylistBtn);
        return panel;
    }
    
    private HBox createPlayerControls() {
        HBox controls = new HBox(20);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(15, 30, 15, 30));
        
        // Now Playing Info
        VBox nowPlaying = new VBox(5);
        nowPlaying.setPrefWidth(200);
        
        currentTrackLabel = new Label("No track playing");
        currentTrackLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        
        currentArtistLabel = new Label("");
        currentArtistLabel.setStyle("-fx-text-fill: #b3b3b3; -fx-font-size: 12px;");
        
        nowPlaying.getChildren().addAll(currentTrackLabel, currentArtistLabel);
        
        // Control Buttons
        Button prevButton = new Button("⏮");
        prevButton.getStyleClass().add("control-button");
        prevButton.setOnAction(e -> playbackService.previous());
        
        playPauseButton = new Button("▶");
        playPauseButton.getStyleClass().add("play-button");
        playPauseButton.setOnAction(e -> togglePlayPause());
        
        Button nextButton = new Button("⏭");
        nextButton.getStyleClass().add("control-button");
        nextButton.setOnAction(e -> playbackService.next());
        
        Button shuffleButton = new Button("🔀");
        shuffleButton.getStyleClass().add("control-button");
        shuffleButton.setOnAction(e -> playbackService.toggleShuffle());
        
        Button repeatButton = new Button("🔁");
        repeatButton.getStyleClass().add("control-button");
        repeatButton.setOnAction(e -> 
            playbackService.repeatProperty().set(!playbackService.repeatProperty().get())
        );
        
        HBox mainControls = new HBox(10,
            shuffleButton,
            prevButton,
            playPauseButton,
            nextButton,
            repeatButton
        );
        mainControls.setAlignment(Pos.CENTER);
        
        // Progress Bar
        VBox progressBox = new VBox(5);
        progressBox.setAlignment(Pos.CENTER);
        
        HBox timeBox = new HBox(10);
        timeBox.setAlignment(Pos.CENTER);
        
        timeLabel = new Label("0:00");
        timeLabel.getStyleClass().add("time-label");
        
        progressSlider = new Slider(0, 1, 0);
        progressSlider.getStyleClass().add("progress-bar");
        progressSlider.setPrefWidth(400);
        progressSlider.valueProperty().addListener((obs, old, val) -> {
            if (progressSlider.isValueChanging()) {
                playbackService.seek(val.doubleValue());
            }
        });
        
        totalTimeLabel = new Label("0:00");
        totalTimeLabel.getStyleClass().add("time-label");
        
        timeBox.getChildren().addAll(timeLabel, progressSlider, totalTimeLabel);
        
        // Volume Control
        HBox volumeBox = new HBox(10);
        volumeBox.setAlignment(Pos.CENTER);
        
        Label volumeIcon = new Label("🔊");
        volumeIcon.setStyle("-fx-text-fill: white;");
        
        volumeSlider = new Slider(0, 1, 0.7);
        volumeSlider.getStyleClass().add("volume-slider");
        volumeSlider.setPrefWidth(100);
        volumeSlider.valueProperty().addListener((obs, old, val) -> 
            playbackService.setVolume(val.doubleValue())
        );
        
        volumeBox.getChildren().addAll(volumeIcon, volumeSlider);
        
        progressBox.getChildren().add(timeBox);
        
        controls.getChildren().addAll(nowPlaying, mainControls, progressBox, volumeBox);
        HBox.setHgrow(progressBox, Priority.ALWAYS);
        
        return controls;
    }
    
    private void setupBindings() {
        playbackService.currentTrackProperty().addListener((obs, old, track) -> {
            if (track != null) {
                currentTrackLabel.setText(track.getTitle());
                currentArtistLabel.setText(track.getArtist());
                loadAlbumArt(track);
            }
        });
        
        playbackService.progressProperty().addListener((obs, old, val) -> {
            if (!progressSlider.isValueChanging()) {
                progressSlider.setValue(val.doubleValue());
            }
        });
        
        playbackService.currentTimeProperty().addListener((obs, old, time) -> 
            timeLabel.setText(time)
        );
        
        playbackService.totalTimeProperty().addListener((obs, old, time) -> 
            totalTimeLabel.setText(time)
        );
        
        playbackService.playingProperty().addListener((obs, old, playing) -> {
            playPauseButton.setText(playing ? "⏸" : "▶");
        });
    }
    
    private void togglePlayPause() {
        if (playbackService.isPlaying()) {
            playbackService.pause();
        } else {
            playbackService.play();
        }
    }
    
    private void searchTracks() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) return;
        
        apiService.searchTracks(query, 20)
            .thenAccept(tracks -> 
                Platform.runLater(() -> {
                    searchResultsList.getItems().setAll(tracks);
                    loadAlbumArts(tracks);
                })
            );
    }
    
    private void loadTrendingTracks() {
        apiService.getTrendingTracks(20)
            .thenAccept(tracks -> 
                Platform.runLater(() -> {
                    searchResultsList.getItems().setAll(tracks);
                    loadAlbumArts(tracks);
                })
            );
    }
    
    private void loadGenreTracks(String genre) {
        apiService.getTracksByGenre(genre.toLowerCase(), 20)
            .thenAccept(tracks -> 
                Platform.runLater(() -> {
                    searchResultsList.getItems().setAll(tracks);
                    loadAlbumArts(tracks);
                })
            );
    }
    
    private void loadAlbumArts(List<AudioTrack> tracks) {
        for (AudioTrack track : tracks) {
            String imageUrl = track.getCoverImageSmallUrl();
            if (imageUrl != null && !imageUrl.isEmpty()) {
                apiService.loadAlbumImage(imageUrl)
                    .thenAccept(image -> 
                        Platform.runLater(() -> {
                            track.setAlbumArt(image);
                            searchResultsList.refresh();
                        })
                    );
            }
        }
    }
    
    private void loadAlbumArt(AudioTrack track) {
        String imageUrl = track.getCoverImageLargeUrl();
        if (imageUrl != null && !imageUrl.isEmpty()) {
            apiService.loadAlbumImage(imageUrl)
                .thenAccept(image -> 
                    Platform.runLater(() -> albumArtView.setImage(image))
                );
        }
    }
    
    // Custom ListCell for search results
    private class TrackCell extends ListCell<AudioTrack> {
        private final HBox content;
        private final ImageView artView;
        private final Label titleLabel;
        private final Label artistLabel;
        private final Button addButton;
        
        public TrackCell() {
            content = new HBox(10);
            content.setAlignment(Pos.CENTER_LEFT);
            content.setPadding(new Insets(5));
            
            artView = new ImageView();
            artView.setFitWidth(40);
            artView.setFitHeight(40);
            artView.setPreserveRatio(true);
            
            VBox textBox = new VBox(3);
            titleLabel = new Label();
            titleLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
            artistLabel = new Label();
            artistLabel.setStyle("-fx-text-fill: #b3b3b3; -fx-font-size: 11px;");
            textBox.getChildren().addAll(titleLabel, artistLabel);
            
            addButton = new Button("➕");
            addButton.getStyleClass().add("icon-button");
            addButton.setOnAction(e -> {
                AudioTrack track = getItem();
                if (track != null) {
                    playbackService.addToPlaylist(track);
                    playlistView.setItems(playbackService.getPlaylist());
                }
            });
            
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            
            content.getChildren().addAll(artView, textBox, spacer, addButton);
        }
        
        @Override
        protected void updateItem(AudioTrack track, boolean empty) {
            super.updateItem(track, empty);
            
            if (empty || track == null) {
                setGraphic(null);
            } else {
                titleLabel.setText(track.getTitle());
                artistLabel.setText(track.getArtist());
                
                Image art = track.getAlbumArt();
                if (art != null) {
                    artView.setImage(art);
                } else {
                    artView.setImage(null);
                }
                
                setGraphic(content);
            }
        }
    }
    
    // Custom ListCell for playlist
    private class PlaylistCell extends ListCell<AudioTrack> {
        private final HBox content;
        private final Label titleLabel;
        private final Label artistLabel;
        private final Button removeButton;
        
        public PlaylistCell() {
            content = new HBox(10);
            content.setAlignment(Pos.CENTER_LEFT);
            content.setPadding(new Insets(5));
            
            VBox textBox = new VBox(3);
            titleLabel = new Label();
            titleLabel.setStyle("-fx-text-fill: white;");
            artistLabel = new Label();
            artistLabel.setStyle("-fx-text-fill: #b3b3b3; -fx-font-size: 11px;");
            textBox.getChildren().addAll(titleLabel, artistLabel);
            
            removeButton = new Button("❌");
            removeButton.getStyleClass().add("icon-button");
            removeButton.setOnAction(e -> {
                AudioTrack track = getItem();
                if (track != null) {
                    playbackService.removeFromPlaylist(track);
                }
            });
            
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            
            content.getChildren().addAll(textBox, spacer, removeButton);
        }
        
        @Override
        protected void updateItem(AudioTrack track, boolean empty) {
            super.updateItem(track, empty);
            
            if (empty || track == null) {
                setGraphic(null);
            } else {
                titleLabel.setText(track.getTitle());
                artistLabel.setText(track.getArtist());
                
                if (track.equals(playbackService.getCurrentTrack())) {
                    content.setStyle("-fx-background-color: #404040;");
                } else {
                    content.setStyle("");
                }
                
                setGraphic(content);
            }
        }
    }
}
