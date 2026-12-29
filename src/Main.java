import javax.sound.sampled.AudioInputStream;
import java.io.File;

public class Main {
    public static void main() {
        //Audio player java

        String filePath = "YouTube Audio Library - Jingle Bells.wav";
        File file = new File(filePath);
        try{
            AudioInputStream audioStream =
        } catch (Exception e) {
            System.out.println("There was an issue");
        }
    }
}
