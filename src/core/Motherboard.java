package core;

public class Motherboard extends User_components implements Resellable {
	public Motherboard(String t, double p, String n, String c) {
		super(t, p, n, c);
	}

	public Motherboard() {
	}

	@Override
	public double get_resale_value() {
		return getPrice() * 0.40;
	}

}
