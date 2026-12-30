package core;

public class Cpu extends User_components implements Resellable {
	public Cpu(String t, double p, String n, String c) {
		super(t, p, n, c);
	}

	public Cpu() {
	}

	@Override
	public double get_resale_value() {
		return getPrice() * 0.65;
	}

}
