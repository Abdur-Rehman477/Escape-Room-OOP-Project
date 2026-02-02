package src;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

class SoundPlayer {
    private Clip backgroundMusic;
    private boolean musicEnabled = true;
    
    public void playBackgroundMusic() {
        if (!musicEnabled) return;
        
        try {
            File musicFile = new File("music/background.wav");
            if (!musicFile.exists()) {
                System.out.println("Background music file not found: " + musicFile.getAbsolutePath());
                return;
            }
            
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicFile);
            backgroundMusic = AudioSystem.getClip();
            backgroundMusic.open(audioInput);
            
            backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundMusic.start();
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error playing background music: " + e.getMessage());
        }
    }
    
    public void stopBackgroundMusic() {
        if (backgroundMusic != null && backgroundMusic.isRunning()) {
            backgroundMusic.stop();
        }
    }
    
    public void playSoundEffect(String soundName) {
        if (!musicEnabled) return;
        
        new Thread(() -> {
            try {
                File soundFile = new File("music/" + soundName + ".wav");
                if (!soundFile.exists()) {
                    System.out.println("Sound file not found: " + soundFile.getAbsolutePath());
                    return;
                }
                
                AudioInputStream audioInput = AudioSystem.getAudioInputStream(soundFile);
                Clip clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();
                
            } catch (Exception e) {
                System.out.println("Error playing sound " + soundName + ": " + e.getMessage());
            }
        }).start();
    }
    
    public void setMusicEnabled(boolean enabled) {
        this.musicEnabled = enabled;
        if (!enabled) {
            stopBackgroundMusic();
        }
    }
    
    public boolean isMusicEnabled() {
        return musicEnabled;
    }
}
