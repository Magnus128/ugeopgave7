package Opgave4;

import java.util.ArrayList;

public class Main {
	static void main(String[] args) {
		ArrayList<String> data = new ArrayList<>();
		data.add("Espresso, En kraftfuld og koncentreret kaffe, 25.0");
		data.add("Latte, Espresso med dampet mælk, 45.0");
		data.add("Cola, Kold og brusende, 30.0");

		for (String string : data) {
			String[] strings = string.split(",");
			String name = strings[0].trim();
			String description = strings[1].trim();
			String price = strings[2].trim();

			System.out.println(name + " - " + description + " (" + price + " kr)");
		}
	}
}
