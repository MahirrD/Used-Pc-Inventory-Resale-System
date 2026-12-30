package core;


public class Computer {

	private String name;
	private Ram Uram;
	private Cpu Ucpu;
	private Storage Ustorage;
	private Case Ucase;
	private Motherboard Umb;
	private Powersupply Ups;
	private Gpu Ugpu;

	public Computer() {

	}

	public Computer(Ram r, Cpu c, Storage s, Motherboard mb, Powersupply ps, Case ca, Gpu g) {
		Uram = r;
		Ucpu = c;
		Ustorage = s;
		Umb = mb;
		Ups = ps;
		Ugpu = g;
		Ucase = ca;
	}

	public Ram getUram() {
		return Uram;
	}

	public void setUram(Ram uram) {
		Uram = uram;
	}

	public Cpu getUcpu() {
		return Ucpu;
	}

	public void setUcpu(Cpu ucpu) {
		Ucpu = ucpu;
	}

	public Storage getUstorage() {
		return Ustorage;
	}

	public void setUstorage(Storage ustorage) {
		Ustorage = ustorage;
	}

	public Case getUcase() {
		return Ucase;
	}

	public void setUcase(Case ucase) {
		Ucase = ucase;
	}

	public Motherboard getUmb() {
		return Umb;
	}

	public void setUmb(Motherboard umb) {
		Umb = umb;
	}

	public Powersupply getUps() {
		return Ups;
	}

	public void setUps(Powersupply ups) {
		Ups = ups;
	}

	public Gpu getUgpu() {
		return Ugpu;
	}

	public void setUgpu(Gpu ugpu) {
		Ugpu = ugpu;
	}

	@Override
	public String toString() {
		return name + " " + Ucpu.toString() + " " + Ugpu.toString() + " " + Ucase.toString() + " " + Ups.toString()
				+ " " + Umb.toString() + " " + Uram.toString() + Ustorage.toString();

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
