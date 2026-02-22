<div align="center">
  <h1>🎵 fx-player</h1>
  <h3>Full-Stack Audio Player with Spring Boot & JavaFX</h3>
  
  <p>
    <a href="https://github.com/abbumillion/audio-player-app/stargazers">
      <img src="https://img.shields.io/github/stars/abbumillion/audio-player-app?style=for-the-badge&color=1db954" alt="Stars">
    </a>
    <a href="https://github.com/abbumillion/audio-player-app/network/members">
      <img src="https://img.shields.io/github/forks/abbumillion/audio-player-app?style=for-the-badge&color=1db954" alt="Forks">
    </a>
    <a href="https://github.com/abbumillion/audio-player-app/issues">
      <img src="https://img.shields.io/github/issues/abbumillion/audio-player-app?style=for-the-badge&color=1db954" alt="Issues">
    </a>
    <a href="https://github.com/abbumillion/audio-player-app/blob/main/LICENSE">
      <img src="https://img.shields.io/github/license/abbumillion/audio-player-app?style=for-the-badge&color=1db954" alt="License">
    </a>
  </p>
  
  <p>
    <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java" alt="Java 17">
    <img src="https://img.shields.io/badge/Spring%20Boot-3.1.5-brightgreen?style=for-the-badge&logo=spring" alt="Spring Boot 3.1.5">
    <img src="https://img.shields.io/badge/JavaFX-21-blue?style=for-the-badge&logo=java" alt="JavaFX 21">
    <img src="https://img.shields.io/badge/Maven-3.8-red?style=for-the-badge&logo=apache-maven" alt="Maven">
  </p>
  
  <h3>
    <a href="#-features">Features</a> •
    <a href="#-tech-stack">Tech Stack</a> •
    <a href="#-quick-start">Quick Start</a> •
    <a href="#-architecture">Architecture</a> •
    <a href="#-screenshots">Screenshots</a> •
    <a href="#-contributing">Contributing</a>
  </h3>
  
  <img src="https://raw.githubusercontent.com/andreasbm/readme/master/assets/lines/colored.png" alt="Separator">
</div>

## 📋 Overview

**fx-player** is a professional, full-stack audio streaming application that demonstrates modern Java development practices. Built with **Spring Boot** for the backend and **JavaFX** for the desktop client, it features a beautiful dark theme UI, real-time audio visualization, playlist management, and integration with multiple free music APIs.

Perfect for:
- 🎯 **Portfolio showcase** for Java developers
- 📚 **Learning resource** for full-stack Java
- 🎵 **Personal music streaming** solution
- 💼 **Upwork portfolio** piece

---

## ✨ Features

<table>
  <tr>
    <td width="50%">
      <h3>🎨 Modern UI</h3>
      <ul>
        <li>✅ Spotify-like dark theme with CSS</li>
        <li>✅ Responsive layout that adapts to window size</li>
        <li>✅ Smooth animations and transitions</li>
        <li>✅ Album art display with caching</li>
        <li>✅ Hover effects and visual feedback</li>
      </ul>
    </td>
    <td width="50%">
      <h3>🎵 Audio Playback</h3>
      <ul>
        <li>✅ Stream from multiple sources</li>
        <li>✅ Play/Pause/Next/Previous controls</li>
        <li>✅ Progress bar with seeking</li>
        <li>✅ Volume control with mute option</li>
        <li>✅ Now playing display with metadata</li>
      </ul>
    </td>
  </tr>
  <tr>
    <td width="50%">
      <h3>📋 Playlist Management</h3>
      <ul>
        <li>✅ Create custom playlists</li>
        <li>✅ Shuffle and repeat modes</li>
        <li>✅ Add/remove tracks with one click</li>
        <li>✅ Clear playlist functionality</li>
        <li>✅ Now playing indicator</li>
      </ul>
    </td>
    <td width="50%">
      <h3>🔍 Search & Discovery</h3>
      <ul>
        <li>✅ Search by title, artist, or album</li>
        <li>✅ Genre-based browsing (Rock, Pop, Jazz, etc.)</li>
        <li>✅ Trending tracks from multiple sources</li>
        <li>✅ Rich metadata display (duration, play count, likes)</li>
      </ul>
    </td>
  </tr>
  <tr>
    <td width="50%">
      <h3>📊 Audio Visualizer</h3>
      <ul>
        <li>✅ Real-time audio visualization</li>
        <li>✅ Multiple visualizer modes (bars, waves, circle)</li>
        <li>✅ Frequency spectrum display</li>
        <li>✅ Smooth, performant animations</li>
        <li>✅ Click to cycle through modes</li>
      </ul>
    </td>
    <td width="50%">
      <h3>⚡ Performance</h3>
      <ul>
        <li>✅ Caching for album art and API responses</li>
        <li>✅ Asynchronous API calls (non-blocking UI)</li>
        <li>✅ Lazy loading of search results</li>
        <li>✅ Memory-efficient data structures</li>
        <li>✅ Thread-safe operations</li>
      </ul>
    </td>
  </tr>
  <tr>
    <td width="50%">
      <h3>🛡️ Error Handling</h3>
      <ul>
        <li>✅ Graceful fallback to mock data</li>
        <li>✅ Comprehensive logging</li>
        <li>✅ User-friendly error messages</li>
        <li>✅ Connection retry logic</li>
      </ul>
    </td>
    <td width="50%">
      <h3>🔧 Developer Friendly</h3>
      <ul>
        <li>✅ Clean, documented code</li>
        <li>✅ SOLID principles applied</li>
        <li>✅ Design patterns used</li>
        <li>✅ Easy to extend and modify</li>
      </ul>
    </td>
  </tr>
</table>

---

## 🛠 Tech Stack

### Backend
| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Core programming language |
| Spring Boot | 3.1.5 | REST API framework |
| Spring WebFlux | 3.1.5 | Reactive programming |
| Lombok | 1.18.30 | Reduce boilerplate code |
| Maven | 3.8+ | Dependency management |
| SLF4J | 2.0 | Logging facade |

### Frontend
| Technology | Version | Purpose |
|------------|---------|---------|
| JavaFX | 21 | Desktop UI framework |
| MediaPlayer API | 21 | Audio playback engine |
| CSS3 | - | Styling and animations |
| OkHttp | 4.12.0 | HTTP client for API calls |
| Jackson | 2.15.2 | JSON processing |
| Concurrency Utilities | - | Async operations |

### APIs Integrated
| API | Description | Features |
|-----|-------------|----------|
| [Jamendo Music](https://devportal.jamendo.com/) | 500,000+ free tracks | Search, trending, genre browsing |
| [Freesound](https://freesound.org/docs/api/) | 400,000+ sound effects | Sound samples, SFX |
| [Cover Art Archive](https://coverartarchive.org/) | Album artwork | High-quality album covers |
| [MusicBrainz](https://musicbrainz.org/doc/Development/XML_Web_Service/Version_2) | Metadata enrichment | Artist info, release dates |

---

## 🚀 Quick Start

### Prerequisites

Make sure you have the following installed:

```bash
# Check Java version (must be 17+)
java -version

# Check Maven version
mvn -version

# Check JavaFX installation (Linux)
ls /usr/share/openjfx/lib

# For Ubuntu/Debian, install JavaFX if needed
sudo apt update
sudo apt install openjfx
