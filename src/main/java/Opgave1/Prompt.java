package Opgave1;

import java.util.Scanner;

public class Prompt {
	private Scanner scan;

	public Prompt(){
		scan = new Scanner(System.in);
	}

	public int promptNumber(String msg) {
		try {
			System.out.println(msg);
			return Integer.parseInt(scan.nextLine());
		} catch (NumberFormatException e) {
			System.out.println("Input skal være et tal.");
			return promptNumber("Prøv igen: ");
		}
	}
}
