package com.audio.player.model;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AudioTrack {
    private String id;
    private String title;
    private String artist;
    private String album;
    private String duration;
    private String audioUrl;
    private String coverImageUrl;
    private String coverImageSmallUrl;
    private String coverImageLargeUrl;
    private String source;
    private String genre;
    private Integer year;
    private Integer trackNumber;
    private Integer bpm;
    private String key;
    private List<String> tags;
    private String waveformUrl;
    private Integer playCount;
    private Integer likes;
    private LocalDateTime createdAt;
    private String license;
    private String downloadUrl;
    private byte[] albumArtData;
}
