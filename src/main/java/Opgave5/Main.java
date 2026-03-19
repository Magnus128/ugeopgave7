package Opgave5;

import java.util.ArrayList;

public class Main {
	static void main(String[] args) {
		ArrayList<String> data = new ArrayList<>();
		data.add("Espresso, En kraftfuld og koncentreret kaffe, 25.0");
		data.add("Latte, Espresso med dampet mælk, 45.0");
		data.add("Cola, Kold og brusende, 30.0");
		data.add("Vand, Stille kildevand, gratis");

		double priceSum = 0;
		for (String string : data) {
				String[] strings = string.split(",");
				String name = strings[0].trim();
				String description = strings[1].trim();
			try {
				double price = Double.parseDouble(strings[2].trim());
				priceSum += price;
				System.out.println(name + " - " + description + " (" + price + " kr)");
			} catch (NumberFormatException e) {
				System.out.println(name + " - pris ikke genkendt som et tal: " + strings[2].trim());
			}
		}
		System.out.println("Samlet pris på alle drinks: " + priceSum + " kr");

	}
}
