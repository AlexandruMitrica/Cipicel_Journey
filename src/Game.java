import javazoom.jl.player.Player;
import javax.swing.*;
import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class Game {
    private Menu menu;
    private Player musicPlayer;
    private Thread musicThread;
    private boolean isPlaying = false;
    private boolean shouldPlay = true;
    private String musicPath;

    public Game() {
        this.musicPath = "E:\\Java\\Cipicel's Journey\\assets\\sound\\background-music.mp3";
        startBackgroundMusic();

        // Create and show menu
        menu = new Menu();
        menu.setVisible(true);
    }

    private void startBackgroundMusic() {
        shouldPlay = true;
        isPlaying = true;

        musicThread = new Thread(() -> {
            while (shouldPlay) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(musicPath);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                    musicPlayer = new Player(bufferedInputStream);
                    musicPlayer.play();

                    // When the song ends, if we should still be playing, start it again
                    if (shouldPlay && isPlaying) {
                        musicPlayer.close();
                    }
                } catch (Exception e) {
                    System.out.println("Error playing music: " + e.getMessage());
                    e.printStackTrace();
                }

                // Small delay before restarting
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        musicThread.setDaemon(true);
        musicThread.start();
    }

    public void stopMusic() {
        shouldPlay = false;
        isPlaying = false;
        if (musicPlayer != null) {
            musicPlayer.close();
        }
        if (musicThread != null) {
            musicThread.interrupt();
        }
    }

    public void pauseMusic() {
        isPlaying = false;
        if (musicPlayer != null) {
            musicPlayer.close();
        }
    }

    public void resumeMusic() {
        if (!isPlaying) {
            isPlaying = true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Game();
        });
    }
}