package JavaSongFile;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

class Songs{
    public static void main(String[] args){
//        Add the Songs path here [From] music Library and Convert into wav formate.
        String[] songs = {
                "src/JavaSongFile/Cooked - The Grey Room _ Golden Palms.wav",
                "src/JavaSongFile/High Noon - The Grey Room _ Density & Time.wav",
                "src/JavaSongFile/Overboard - The Grey Room _ Golden Palms.wav",
                "src/JavaSongFile/Soaring - The Grey Room _ Golden Palms.wav"
        };


        int current=0;
        try(Scanner sc=new Scanner(System.in)){
            File file=new File(songs[current]);
            AudioInputStream audioStream= AudioSystem.getAudioInputStream(file);
            Clip clip=AudioSystem.getClip();
            clip.open(audioStream);

            String option="";
            while(!option.equals("Q")){
                if(!clip.isRunning() && clip.getMicrosecondPosition() == clip.getMicrosecondLength()){
                    clip.close();
                    current = (current + 1) % songs.length;
                    file = new File(songs[current]);
                    audioStream = AudioSystem.getAudioInputStream(file);
                    clip.open(audioStream);
                    clip.start();
                }

                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = ReStart");
                System.out.println("N = Next");
                System.out.println("B = Back");
                System.out.println("Q = Quit");
                System.out.print("Enter the Choice: ");
                if(sc.hasNext()) option=sc.next().toUpperCase();

                switch(option){
                    case "P"->clip.start();
                    case "S"->clip.stop();
                    case "R"->clip.setMicrosecondPosition(0);
                    case "N"->{
                        clip.close();
                        current=(current+1)%songs.length;
                        file=new File(songs[current]);
                        audioStream=AudioSystem.getAudioInputStream(file);
                        clip.open(audioStream);
                        clip.start();
                    }
                    case "B"->{
                        clip.close();
                        current=(current-1+songs.length)%songs.length;
                        file=new File(songs[current]);
                        audioStream=AudioSystem.getAudioInputStream(file);
                        clip.open(audioStream);
                        clip.start();
                    }
                    case "Q"->clip.close();
                    default-> System.out.println("Invalid Choice !");
                }
            }
        }
        catch(FileNotFoundException e){
            System.out.println("not found");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("Unsupport File");
        }
        catch(IOException e){
            System.out.println("Error occur");
        }
        catch(LineUnavailableException e){
            System.out.println("Unavailable");
        }
    }
}
