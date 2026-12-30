package core;

public class Ram extends User_components implements Resellable {
	public Ram(String t, double p, String n, String c) {
		super(t, p, n, c);
	}

	public Ram() {
	}

	@Override
	public double get_resale_value() {
		return getPrice() * 0.6;
	}

}
