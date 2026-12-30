package core;

public class User_components extends Components {
	private String status;

	public User_components() {

	}

	public User_components(String t, double p, String n, String s) {
		super(t, p, n);
		status = s;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
