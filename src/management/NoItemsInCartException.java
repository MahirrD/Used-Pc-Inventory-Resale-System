package management;

public class NoItemsInCartException extends Exception {
	private String msg;

	public NoItemsInCartException(String s) {
		msg = s;
	}

	public String toString() {
		return "ExceptionCaught: Cart is empty: " + msg;
	}
}
