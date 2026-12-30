# 💻 Used Computer Inventory & Resale Management System

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Swing](https://img.shields.io/badge/GUI-Java%20Swing-5382A1?style=for-the-badge&logo=java&logoColor=white)
![Course](https://img.shields.io/badge/Course-CSE215%20Lab-success?style=for-the-badge)
![Storage](https://img.shields.io/badge/Storage-File%20I%2FO%20(.txt)-lightgrey?style=for-the-badge)

> A desktop application built with **Java** and **Java Swing** designed to help second-hand computer shops manage inventory, calculate component-based resale values, and generate customer invoices—without touching the console.

---

## ✨ Key Features

- **Component-Level Inventory:** Add complete PC builds by entering the name and price of each individual hardware component.
- **Smart Resale Valuation:** Automatically calculates resale prices per part (since different components depreciate at different rates) and sums them up for the total build price.
- **Live Inventory Display:** View all computers currently added to the session/cart inside the GUI.
- **Persistent File Storage:** Save current inventory to `Inventory.txt` and reload previously saved records on demand.
- **Instant Invoicing:** Generate detailed summaries including total computer count, original price, resale price, and overall discount percentage—automatically exported to `invoice.txt`.
- **Interactive Status & Error Handling:** Built-in status bar feedback for successful actions and custom exception alerts.

---

## 🏗️ Architecture & Package Structure

The codebase is cleanly divided into three packages to separate data models, business logic, and the user interface:

```text
src/
├── core/         # Hardware models, abstract base classes, and interfaces
├── management/   # Inventory tracking (ArrayLists), File I/O, invoicing, and custom exceptions
└── ui/           # Java Swing GUI (JFrame, JPanel, GridLayout, ActionListeners)
