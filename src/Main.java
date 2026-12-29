import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main() {
        //Audio player java

        String filePath = "src\\YouTube Audio Library - Jingle Bells.wav";
        File file = new File(filePath);
        Scanner scanner = new Scanner(System.in);
        char response = 0;
        try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            while(response != 'Q'){
                System.out.println("P=Play");
                System.out.println("S=Stop");
                System.out.println("R=Reset");
                System.out.println("Q=Quit");
                System.out.print("Enter a option: ");
                response = scanner.nextLine().toUpperCase().charAt(0);
                switch (response){
                    case 'P' -> clip.start();

                    case 'S' -> clip.stop();

                    case 'R' -> clip.setMicrosecondPosition(0);

                    case 'Q' -> clip.close();

                    default -> System.out.println("Enter a real option");


                }

            }
        }catch (FileNotFoundException e){
            System.out.println("The file cannot be found");
        }
            catch
        (LineUnavailableException e) {
            System.out.println(e);
        }catch (UnsupportedAudioFileException e) {
            System.out.println(e + ": wrong type of file. Please use '.wav','.au','.aiff'");
        } catch (Exception e) {
            System.out.println("There was an issue");
        }
        finally {
            System.out.println("Program is finished");
        }
        scanner.close();
    }
}
