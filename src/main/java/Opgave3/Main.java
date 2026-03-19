package Opgave3;

import java.io.FileNotFoundException;
import java.io.FileReader;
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
		FileReader reader = new FileReader(path);
		Scanner scan = new Scanner(reader);
		ArrayList<String> list = new ArrayList<>();
		while (scan.hasNextLine()) {
			list.add(scan.nextLine());
		}
		return list;
	}

}
