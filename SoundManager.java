//ASHER ROYCE ANTHONY
import javax.sound.sampled.*;
import java.io.File;

public class SoundManager {

    private Clip music;

    public void playMusic() {

        try {

            File file = new File("background.wav");

            AudioInputStream audio =
                AudioSystem.getAudioInputStream(file);

            music = AudioSystem.getClip();
            music.open(audio);
            audio.close();

            music.loop(Clip.LOOP_CONTINUOUSLY);

        }

        catch (Exception e) {

            System.out.println("Unable to play music: " + e.getMessage());
        }
    }
}
