package management;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import core.*;

public class Store {
	private ArrayList<User_components> parts;
	private ArrayList<Computer> computers;
	private ArrayList<Double> prices;
	private ArrayList<Double> discountedPrices;

	public void addPart(User_components x) {
		parts.add(x);
	}

	public void addComputer(Computer x) {
		computers.add(x);
	}

	public void addPrices(Double x) {
		prices.add(x);
	}

	public void addDiscountedPrices(Double x) {
		discountedPrices.add(x);
	}

	public ArrayList<User_components> getParts() {
		return parts;
	}

	public void setParts(ArrayList<User_components> parts) {
		this.parts = parts;
	}

	public ArrayList<Computer> getComputers() {
		return computers;
	}

	public void setComputers(ArrayList<Computer> computers) {
		this.computers = computers;
	}

	public ArrayList<Double> getPrices() {
		return prices;
	}

	public void setPrices(ArrayList<Double> p) {
		this.prices = p;
	}

	public ArrayList<Double> getDiscountedPrices() {
		return this.discountedPrices;
	}

	public void setDiscountedPrices(ArrayList<Double> p) {
		this.discountedPrices = p;
	}

	public Store() {
		parts = new ArrayList<User_components>();
		computers = new ArrayList<Computer>();
		prices = new ArrayList<Double>();
		discountedPrices = new ArrayList<Double>();
	}

	public void loadInventory() {
		File fileR = new File("Inventory.txt");
		Ram r = new Ram();
		Cpu cpu = new Cpu();
		Case c = new Case();
		Powersupply ps = new Powersupply();
		Motherboard mb = new Motherboard();
		Storage st = new Storage();
		Gpu gpu = new Gpu();
		double total = 0;
		double discountedTotal = 0;
		int count = 0;

		try (Scanner inFile = new Scanner(fileR)) {

			while (inFile.hasNextLine()) {

				String name, condition;

				String part = inFile.nextLine();
				double price;

				switch (part) {
				case "Ram":
					count++;

					price = inFile.nextDouble();
					if (inFile.hasNextLine()) {
						inFile.nextLine();
					}
					name = inFile.nextLine();
					condition = inFile.nextLine();

					parts.add(new Ram("Ram", price, name, condition));
					r = (Ram) parts.get(parts.size() - 1);
					total += price;
					discountedTotal += r.get_resale_value();
					break;

				case "Cpu":
					count++;

					price = inFile.nextDouble();
					if (inFile.hasNextLine()) {
						inFile.nextLine();
					}
					name = inFile.nextLine();
					condition = inFile.nextLine();

					parts.add(new Cpu("Cpu", price, name, condition));
					cpu = (Cpu) parts.get(parts.size() - 1);
					total += price;
					discountedTotal += cpu.get_resale_value();

					break;

				case "Gpu":
					count++;

					price = inFile.nextDouble();
					if (inFile.hasNextLine()) {
						inFile.nextLine();
					}
					name = inFile.nextLine();
					condition = inFile.nextLine();

					parts.add(new Gpu("Gpu", price, name, condition));
					gpu = (Gpu) parts.get(parts.size() - 1);
					total += price;
					discountedTotal += gpu.get_resale_value();

					break;

				case "Storage":
					count++;

					price = inFile.nextDouble();
					if (inFile.hasNextLine()) {
						inFile.nextLine();
					}
					name = inFile.nextLine();
					condition = inFile.nextLine();

					parts.add(new Storage("Storage", price, name, condition));
					st = (Storage) parts.get(parts.size() - 1);
					total += price;
					discountedTotal += st.get_resale_value();

					break;

				case "Case":
					count++;

					price = inFile.nextDouble();
					if (inFile.hasNextLine()) {
						inFile.nextLine();
					}
					name = inFile.nextLine();
					condition = inFile.nextLine();

					parts.add(new Case("Case", price, name, condition));
					c = (Case) parts.get(parts.size() - 1);
					total += price;
					discountedTotal += c.get_resale_value();

					break;

				case "Motherboard":
					count++;

					price = inFile.nextDouble();
					if (inFile.hasNextLine()) {
						inFile.nextLine();
					}
					name = inFile.nextLine();
					condition = inFile.nextLine();

					parts.add(new Motherboard("Motherboard", price, name, condition));
					mb = (Motherboard) parts.get(parts.size() - 1);
					total += price;
					discountedTotal += mb.get_resale_value();

					break;

				case "Powersupply":
					count++;

					price = inFile.nextDouble();
					if (inFile.hasNextLine()) {
						inFile.nextLine();
					}
					name = inFile.nextLine();
					condition = inFile.nextLine();

					parts.add(new Powersupply("Powersupply", price, name, condition));
					ps = (Powersupply) parts.get(parts.size() - 1);
					total += price;
					discountedTotal += ps.get_resale_value();

					break;

				}

				if (count == 7) {
					Computer comp = new Computer(r, cpu, st, mb, ps, c, gpu);
					comp.setName("Computer #" + computers.size());
					computers.add(comp);
					prices.add(total);
					discountedPrices.add(discountedTotal);

					for (int i = parts.size() - 1; i > -1; i--) {
						parts.remove(i);
					}
					count = 0;
					total = 0;
					discountedTotal = 0;
				}

			}

		} catch (FileNotFoundException e) {
			System.out.println("Exception: " + e);
		}

	}

	public void saveInventory() throws NoItemsInCartException {
		if (computers.size() < 1) {
			throw new NoItemsInCartException("EMPTY");
		} else {

			try (FileWriter w = new FileWriter("Inventory.txt")) {
				for (Computer x : computers) {
					w.write(x.getUram().getType() + "\n");
					w.write("" + x.getUram().getPrice() + "\n");
					w.write(x.getUram().getName() + "\n");
					w.write(x.getUram().getStatus() + "\n");

					w.write(x.getUcpu().getType() + "\n");
					w.write("" + x.getUcpu().getPrice() + "\n");
					w.write(x.getUcpu().getName() + "\n");
					w.write(x.getUcpu().getStatus() + "\n");

					w.write(x.getUstorage().getType() + "\n");
					w.write("" + x.getUstorage().getPrice() + "\n");
					w.write(x.getUstorage().getName() + "\n");
					w.write(x.getUstorage().getStatus() + "\n");

					w.write(x.getUcase().getType() + "\n");
					w.write("" + x.getUcase().getPrice() + "\n");
					w.write(x.getUcase().getName() + "\n");
					w.write(x.getUcase().getStatus() + "\n");

					w.write(x.getUmb().getType() + "\n");
					w.write("" + x.getUmb().getPrice() + "\n");
					w.write(x.getUmb().getName() + "\n");
					w.write(x.getUmb().getStatus() + "\n");

					w.write(x.getUps().getType() + "\n");
					w.write("" + x.getUps().getPrice() + "\n");
					w.write(x.getUps().getName() + "\n");
					w.write(x.getUps().getStatus() + "\n");

					w.write(x.getUgpu().getType() + "\n");
					w.write("" + x.getUgpu().getPrice() + "\n");
					w.write(x.getUgpu().getName() + "\n");
					w.write(x.getUgpu().getStatus() + "\n");

				}

			} catch (IOException f) {
				System.out.println(f);

			}
		}

	}

	public void generateInvoice() throws NoItemsInCartException {
		if (computers.size() < 1) {
			throw new NoItemsInCartException("EMPTY CART NO INVOICE");
		} else {
			try (FileWriter w = new FileWriter("invoice.txt", true)) {
				double totalPrices = 0;
				double totalDiscountedPrice = 0;

				for (int i = 0; i < computers.size(); i++) {

					w.write(computers.get(i).getName());
					w.write("  BDT:" + prices.get(i) + "\n");
					totalPrices += prices.get(i);
					totalDiscountedPrice += discountedPrices.get(i);
				}

				w.write("-----------------------\n");
				double discounted_price = totalPrices - totalDiscountedPrice == 0 ? 0
						: ((totalPrices - totalDiscountedPrice) / totalPrices) * 100;
				String discounted = String.format("%.2f", discounted_price);

				w.write("Items:" + computers.size() + "      BDT:" + totalPrices);
				w.write("\nItems:" + computers.size() + "      BDT:" + (int) totalDiscountedPrice);
				w.write("  Discounted  by " + discounted + " %\n\n\n\n");

			} catch (IOException f) {
				System.out.println(f);

			}
		}

	}

}
