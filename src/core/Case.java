package core;

public class Case extends User_components implements Resellable {
	public Case(String t, double p, String n, String c) {
		super(t, p, n, c);
	}

	public Case() {
	}

	@Override
	public double get_resale_value() {
		return getPrice() * 0.85;
	}

}
