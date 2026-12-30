package ui;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import core.Computer;
import core.*;
import management.NoItemsInCartException;
import management.Store;

class ui extends JFrame {
	Store s = new Store();
	private JLabel showStatusLabel;

	public void showDashboard() {
		setVisible(true);
	}

	public ui() {
		setTitle("Dashboard");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(700, 800);
		setLocationRelativeTo(null);
		setResizable(false);
		JPanel mP = new JPanel(new GridLayout(6, 1, 0, 0));

		mP.setBorder(new EmptyBorder(10, 10, 10, 10));
		JPanel ButtonSpace = new JPanel(new GridLayout(1, 3, 30, 20));

		JButton addComputer, loadInv, SaveInv;
		addComputer = new JButton("Add Computer");
		loadInv = new JButton("Load Inventory");
		SaveInv = new JButton("Save Inventory");
		ButtonSpace.add(SaveInv);
		ButtonSpace.add(addComputer);
		ButtonSpace.add(loadInv);

		mP.add(ButtonSpace);

		JLabel n = new JLabel("name");
		JLabel p = new JLabel("price");

		JLabel dud = new JLabel("");

		JPanel InputSpace = new JPanel(new GridLayout(8, 3, 5, 0)); // 7 fields + 1 button row
		JTextField ramField = new JTextField("ram");
		JTextField caseField = new JTextField("case");
		JTextField psuField = new JTextField("psu");
		JTextField motherboardField = new JTextField("mb");
		JTextField gpuField = new JTextField("gpu");
		JTextField storageField = new JTextField("sto");
		JTextField cpuField = new JTextField("cpu");

		JTextField priceRamField = new JTextField("10");
		JTextField priceCaseField = new JTextField("10");
		JTextField pricePsuField = new JTextField("10");
		JTextField priceMotherboardField = new JTextField("10");
		JTextField priceGpuField = new JTextField("10");
		JTextField priceStorageField = new JTextField("10");
		JTextField priceCpuField = new JTextField("10");

		InputSpace.add(dud);
		InputSpace.add(n);

		InputSpace.add(p);

		InputSpace.add(new JLabel("RAM:"));
		InputSpace.add(ramField);
		InputSpace.add(priceRamField);
		InputSpace.add(new JLabel("Case:"));
		InputSpace.add(caseField);
		InputSpace.add(priceCaseField);
		InputSpace.add(new JLabel("Power Supply:"));
		InputSpace.add(psuField);
		InputSpace.add(pricePsuField);
		InputSpace.add(new JLabel("Motherboard:"));
		InputSpace.add(motherboardField);
		InputSpace.add(priceMotherboardField);
		InputSpace.add(new JLabel("GPU:"));
		InputSpace.add(gpuField);
		InputSpace.add(priceGpuField);
		InputSpace.add(new JLabel("Storage:"));
		InputSpace.add(storageField);
		InputSpace.add(priceStorageField);
		InputSpace.add(new JLabel("CPU:"));
		InputSpace.add(cpuField);
		InputSpace.add(priceCpuField);

		mP.add(InputSpace);

		JPanel in = new JPanel(new GridLayout(2, 2, 10, 10));
		JButton invoice = new JButton("Generate Invoice");
		JLabel noOfItems = new JLabel("Items #:");
		JLabel total = new JLabel("BDT:");
		JLabel totaldis = new JLabel("BDT:");

		in.add(noOfItems);
		in.add(total);
		in.add(totaldis);

		JTextField results = new JTextField("");

		mP.add(results);

		mP.add(in);
		mP.add(invoice);

		invoice.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				try {
					s.generateInvoice();
					showStatusLabel.setText("Invoice Generated");
					double d = 0;
					double t = 0;
					for (int i = 0; i < s.getPrices().size(); i++) {
						t += s.getPrices().get(i);
						d += s.getDiscountedPrices().get(i);
					}
					showCheckout(noOfItems, total, totaldis, t - d);
				} catch (NoItemsInCartException e1) {
					showStatusLabel.setText("Error: " + e1);
					System.out.println(e1);
				}

			}
		});
		SaveInv.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				try {
					showStatusLabel.setText("Inventory Saved");

					s.saveInventory();
				} catch (NoItemsInCartException e1) {
					showStatusLabel.setText("Error: " + e1);

					System.out.println(e1);
				}

			}
		});
		loadInv.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				s.loadInventory();
				showInventory(results);
				showStatusLabel.setText("Inventory Loaded");

			}
		});
		addComputer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String r, c, ps, mb, gpu, cpu, sto;
				double rPrice, cPrice, psPrice, mbPrice, gpuPrice, cpuPrice, stoPrice;
				r = ramField.getText();
				c = caseField.getText();
				ps = psuField.getText();
				mb = motherboardField.getText();
				gpu = gpuField.getText();
				cpu = cpuField.getText();
				sto = storageField.getText();

				rPrice = Double.parseDouble(priceRamField.getText());
				cPrice = Double.parseDouble(priceCaseField.getText());
				psPrice = Double.parseDouble(pricePsuField.getText());
				mbPrice = Double.parseDouble(priceMotherboardField.getText());
				gpuPrice = Double.parseDouble(priceGpuField.getText());
				cpuPrice = Double.parseDouble(priceCpuField.getText());
				stoPrice = Double.parseDouble(priceStorageField.getText());
				double total = rPrice + cPrice + psPrice + mbPrice + gpuPrice + cpuPrice + stoPrice;
				String condition = "GOOD";
				double disTotal = 0;

				Computer comp = new Computer(new Ram("Ram", rPrice, r, condition),
						new Cpu("Cpu", cpuPrice, cpu, condition), new Storage("Storage", stoPrice, sto, condition),
						new Motherboard("Motherboard", mbPrice, mb, condition),
						new Powersupply("Powersupply", psPrice, ps, condition), new Case("Case", cPrice, c, condition),
						new Gpu("Gpu", gpuPrice, gpu, condition));
				comp.setName("Computer #" + s.getComputers().size());
				disTotal = comp.getUcase().get_resale_value() + comp.getUcpu().get_resale_value()
						+ comp.getUgpu().get_resale_value() + comp.getUmb().get_resale_value()
						+ comp.getUps().get_resale_value() + comp.getUram().get_resale_value()
						+ comp.getUstorage().get_resale_value();
				s.addComputer(comp);

				s.addPrices(total);
				s.addDiscountedPrices(disTotal);
				showInventory(results);

				showStatusLabel.setText("Computer added to cart");
			}

		});

		showStatusLabel = new JLabel("Status Messages will appear here");
		mP.add(showStatusLabel);

		add(mP);

	}

	private void showInventory(JTextField results) {
		String o = "";
		for (int i = 0; i < s.getComputers().size(); i++) {
			o += " [";

			o += s.getComputers().get(i).getName() + " Price: BDT" + s.getPrices().get(i);
			o += "] ";

		}
		results.setText(o);
	}

	private void showCheckout(JLabel noOfItems, JLabel total, JLabel distotal, double discounted_amount) {
		String o = "Item #:";
		String o2 = "BDT:";
		String o3 = "BDT:";
		o += s.getComputers().size();
		double t = 0;
		double d = 0;
		for (double x : s.getPrices()) {
			t += x;
		}
		for (double x : s.getDiscountedPrices()) {
			d += x;
		}
		o2 += t;

		if (discounted_amount == 0) {
			t = 0;
		} else {
			t = (discounted_amount / t) * 100;
		}
		String discounted = String.format("%.2f", t);

		o3 += (int) d + " (discounted by " + discounted + "% )";
		noOfItems.setText(o);
		total.setText(o2);
		distotal.setText(o3);
	}

}

public class Gui {

	public static void main(String[] args) {
		ui u = new ui();
		u.showDashboard();

	}

}
