package core;

public class Storage extends User_components implements Resellable {
	public Storage(String t, double p, String n, String c) {
		super(t, p, n, c);
	}

	public Storage() {
	}

	@Override
	public double get_resale_value() {
		return getPrice() * 0.72;
	}

}
