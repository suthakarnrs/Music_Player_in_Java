package Music;

import java.io.File;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String filepath ="src\\music1.wav";
		File file = new File(filepath);
		
		try(Scanner scanner = new Scanner(System.in);
				AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);)
		{
			
			Clip clip = AudioSystem.getClip();
			clip.open(audioStream);
			
//			clip.start();
			
			String response="";
			
			while(!response.equals("Q")) {
				System.out.println("P = Play");
				System.out.println("S = Stop");
				System.out.println("R = Reset");
				System.out.println("Q = Quit");
				System.out.print("Enter your choice");
				
				response = scanner.next().toUpperCase();
				
				switch(response) {
				case "P" -> clip.start();
				case "S" -> clip.stop();
				case "R" -> clip.setMicrosecondPosition(0);
				case "Q" -> clip.close();
				default -> System.out.println("invalid choice");
				
				}
			}
			
			
		}catch(Exception e) {
			System.out.println("Something went wrong !!");
			
			
		}
		
		

	}

}
