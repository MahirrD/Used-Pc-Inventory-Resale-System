package core;

public class Powersupply extends User_components implements Resellable {
	public Powersupply(String t, double p, String n, String c) {
		super(t, p, n, c);
	}

	public Powersupply() {
	}

	@Override
	public double get_resale_value() {
		return getPrice() * 0.2;
	}

}
