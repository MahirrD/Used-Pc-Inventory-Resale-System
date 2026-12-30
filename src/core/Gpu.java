package core;

public class Gpu extends User_components implements Resellable {
	public Gpu(String t,double p,String n,String c) {
		super(t,p,n, c);
	}
	public Gpu() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public double get_resale_value(){
		return getPrice() * 0.70;
	}
	
	
}