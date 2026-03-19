package Opgave6;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;

public class Cafe {
	ArrayList<Drink> coffeeMenu;
	String header;

	public void loadData() {
		coffeeMenu = new ArrayList<>();
		try {
			Scanner scanner = new Scanner(new File("src/main/resources/menu.csv"));
			ArrayList<String> lines = new ArrayList<>();
			header = scanner.nextLine(); // Gemmer og springer over header

			while (scanner.hasNextLine()) {
				lines.add(scanner.nextLine());
			}

			for (String line : lines) {
				String[] values = line.split(",");
				String name = values[0].trim();
				try {
					int price = Integer.parseInt(values[1].trim());
					int soldNumber = Integer.parseInt(values[2].trim());
					coffeeMenu.add(new Drink(name, price, soldNumber));
				} catch (NumberFormatException e) {
					System.out.println(e.getMessage());
				}
			}
		} catch (FileNotFoundException e) {
			System.out.println("Fil ikke fundet");
		}
	}

	public void saveData() {
		try (FileWriter writer = new FileWriter("src/main/resources/menu.csv")) {
			StringBuilder sb = new StringBuilder();
			sb.append(header);
			for (Drink drink : coffeeMenu) {
				sb.append("\n").append(drink.getName());
				sb.append(", ").append(drink.getPrice());
				sb.append(", ").append(drink.getSoldNumber());
			}
			writer.write(sb.toString());
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

	public void showMenu() {
		Scanner scanner = new Scanner(System.in);
		int tab = 0;

		int i = 1;
		for (Drink drink : coffeeMenu) {
			System.out.println(i + ".  " + drink.getName() + " - " + drink.getPrice() + " kr");
			i++;
		}

		String input = "";
		while (!input.equals("0")) {
			System.out.println("Vælg en kaffe ved at indtaste det tilsvarende nummer (indtast 0 for at afslutte)");
			input = scanner.nextLine();
			switch (input) {
				case "1":
					tab += coffeeMenu.get(0).getPrice();
					coffeeMenu.get(0).incrementSoldNumber();
					System.out.println(coffeeMenu.get(0).getName() + " tilføjet til bestilling.");
					break;
				case "2":
					tab += coffeeMenu.get(1).getPrice();
					coffeeMenu.get(1).incrementSoldNumber();
					System.out.println(coffeeMenu.get(1).getName() + " tilføjet til bestilling.");
					break;
				case "3":
					tab += coffeeMenu.get(2).getPrice();
					coffeeMenu.get(2).incrementSoldNumber();
					System.out.println(coffeeMenu.get(2).getName() + " tilføjet til bestilling.");
					break;
			}
		}
		System.out.println("Samlede regning: " + tab + " kr.");
		System.out.println("Tak for din bestilling!");
	}
}
