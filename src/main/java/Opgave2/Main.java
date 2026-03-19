package Opgave2;

import java.util.ArrayList;

public class Main {
	static void main(String[] args) {
		//2
		Drink drink = new Drink();

		try {
			drink.setPrice(-1);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}

		//2b
		ArrayList<String> list = new ArrayList<>();
		list.add("foo");
		list.add("bar");
		list.add("baz");
		list.add("qux");

		try {
			System.out.println(getItem(list, 1));
			System.out.println(getItem(list, 4));
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}

	public static String getItem(ArrayList<String> items, int index) throws IllegalArgumentException{
		try {
			return items.get(index);
		} catch (IndexOutOfBoundsException e) {
			throw new IllegalArgumentException("Index uden for listens gyldige range. Gyldig range er 0 - " +
					(items.size() - 1) + ".");
		}
	}
}
