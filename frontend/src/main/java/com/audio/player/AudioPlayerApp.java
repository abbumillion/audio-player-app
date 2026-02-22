package com.audio.player;

import com.audio.player.ui.MainView;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class AudioPlayerApp extends Application {
    
    private static Stage primaryStage;
    
    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        
        MainView mainView = new MainView();
        Scene scene = new Scene(mainView, 1300, 800);
        
        // Load CSS safely
        try {
            String cssPath = getClass().getResource("/styles/dark-theme.css").toExternalForm();
            scene.getStylesheets().add(cssPath);
            System.out.println("✅ CSS loaded successfully");
        } catch (Exception e) {
            System.out.println("⚠️ CSS not found, using default styles");
        }
        
        stage.setTitle("🎵 Audio Player - Stream from Open APIs");
        
        // Load icon safely
        try {
            Image icon = new Image(getClass().getResourceAsStream("/icons/app-icon.png"));
            stage.getIcons().add(icon);
            System.out.println("✅ Icon loaded successfully");
        } catch (Exception e) {
            System.out.println("⚠️ Icon not found, using default");
        }
        
        stage.setScene(scene);
        stage.setOnCloseRequest(e -> {
            Platform.exit();
            System.exit(0);
        });
        stage.show();
        
        System.out.println("✅ Audio Player started successfully!");
    }
    
    public static Stage getPrimaryStage() {
        return primaryStage;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
