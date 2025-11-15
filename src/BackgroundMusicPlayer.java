import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class BackgroundMusicPlayer implements Runnable {
	private static volatile BackgroundMusicPlayer instance;
    private Clip clip;
    private boolean isPaused = false;
    private String currentSongFilePath;
    private boolean changeSong = false;
    private Thread t;

    private BackgroundMusicPlayer() {
        t = new Thread(this);
        t.start();
    }

    public static synchronized BackgroundMusicPlayer getInstance() {
        if (instance == null) {
            instance = new BackgroundMusicPlayer();
        }
        return instance;
    }
    
    @Override
    public void run() {
        while (t.isAlive()) {
            if (currentSongFilePath != null) {
                playCurrentSong();
            } else {
                // No song is set, wait for one to be set
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                continue;
            }
        }
    }

    public synchronized void setSong(String filePath) {
        this.currentSongFilePath = filePath;
        changeSong = true;
    }

    public void pause() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            isPaused = true;
        }
    }

    public void resume() {
        if (clip != null && isPaused) {
            clip.start();
            isPaused = false;
        }
    }

    public synchronized void stop() {
    	currentSongFilePath = null;
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }
    
    public void volumeUp() {
        if (clip != null) {
            FloatControl volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float newValue = volume.getValue() + 10.0f;
            if (newValue > volume.getMaximum()) {
                newValue = volume.getMaximum();
            }
            volume.setValue(newValue);
        }
    }

    public void volumeDown() {
        if (clip != null) {
            FloatControl volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float newValue = volume.getValue() - 10.0f;
            if (newValue < volume.getMinimum()) {
                newValue = volume.getMinimum();
            }
            volume.setValue(newValue);
        }
    }


    private void playCurrentSong() {
        try {
            // Stop the current clip if playing
            if (changeSong) {
                if(clip != null && clip.isOpen()) {
                	clip.stop();
                    clip.close();
                }  
                // Create a new clip for the new song
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(currentSongFilePath));
                clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY); // Loop the music continuously
                clip.start();
                volumeDown();
                changeSong = false;
            }
            
        } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
        	UI.getInstance().println("Audio file not found!");
            e.printStackTrace();
            try {
				Thread.sleep(1000);
			} catch (InterruptedException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
        }
    }

    public Thread getThread() {
        return t;
    }
}