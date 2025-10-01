package core;

import java.util.Arrays;
import java.util.List;

public class MusicPlayer {
    private final List<String> playlist = Arrays.asList("Song A", "Song B", "Song C", "Song D");
    private int currentTrack = 0;
    private boolean isPlaying = false;

    public void play() {
        if (!isPlaying) {
            isPlaying = true;
            System.out.println("Playing: " + playlist.get(currentTrack));
        } else {
            System.out.println("Already playing: " + playlist.get(currentTrack));
        }
    }

    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            System.out.println("Paused: " + playlist.get(currentTrack));
        } else {
            System.out.println("Music is already paused.");
        }
    }

    public void nextTrack() {
        currentTrack = (currentTrack + 1) % playlist.size();
        System.out.println("Switched to next track: " + playlist.get(currentTrack));
        if (isPlaying) {
            System.out.println("Playing: " + playlist.get(currentTrack));
        }
    }

    public void previousTrack() {
        currentTrack = (currentTrack - 1 + playlist.size()) % playlist.size();
        System.out.println("Switched to previous track: " + playlist.get(currentTrack));
        if (isPlaying) {
            System.out.println("Playing: " + playlist.get(currentTrack));
        }
    }
}
