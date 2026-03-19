package Opgave3b;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	static void main(String[] args) {
		try {
			for (String line : readLines("src/main/resources/LoremIpsum.txt")) System.out.println(line);
			for (String line : readLines("main/resources/LoremIpsum.txt")) System.out.println(line);
		} catch (FileNotFoundException e) {
			System.out.println("Filen findes ikke.");
		}
	}

	public static ArrayList<String> readLines(String path) throws FileNotFoundException {
		ArrayList<String> lines = new ArrayList<>();
		Scanner scan = new Scanner(new File(path));
		while (scan.hasNextLine()) {
			lines.add(scan.nextLine());
		}
		scan.close();
		return lines;
	}

}
