package core;

public interface Resellable {
	public default double get_resale_value() {
		return 0;
	}

	public default double get_resale_value(double extraDiscount) {
		return get_resale_value() * (1 - extraDiscount / 100);
	}
}
