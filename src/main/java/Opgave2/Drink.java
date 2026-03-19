package Opgave2;

public class Drink {
	private double price;

	public Drink() {
		price = 0;
	}

	public void setPrice(double price) throws IllegalArgumentException {
		if (price >= 0) this.price = price;
		else throw new IllegalArgumentException("Prisen må ikke være mindre end 0.");
	}
}
