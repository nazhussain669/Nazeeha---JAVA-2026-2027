package javaPack;

import java.util.Scanner;

public class ShoppingCatalog {

	public static void main(String[] args) {
		Scanner allinput = new Scanner(System.in);
		double SALES_TAX_RATE = 0.08;

		Product[] catalog = new Product[5];
		catalog[0] = new Product("Smart Watch", 24.99, "Electronics", 15);
		catalog[1] = new Product("The Wizard Of Oz", 39.50, "Books", 8);
		catalog[2] = new Product("Adidas Backpack", 45.00);
		catalog[3] = new Product();
		catalog[4] = new Product("Graphing Calculator", 12.75, "Electronics", 25);

		System.out.println("Welcome to AliExpress");
		for (int i = 0; i < catalog.length; i++) {
			System.out.println((i + 1) + ". " + catalog[i].toString());
		}

		System.out.print("\nEnter the product ID to purchase (1-5): ");
		int choice = allinput.nextInt();

		if (choice < 1 || choice > 5) {
			System.out.println("Invalid product ID.");
		} else {
			System.out.print("Enter quantity for " + catalog[choice - 1].getName() + ": ");
			int qty = allinput.nextInt();

			if (qty <= 0 || qty > catalog[choice - 1].getStock()) {
				System.out.println("Invalid quantity. Available stock is " + catalog[choice - 1].getStock() + ".");
			} else {
				catalog[choice - 1].reduceStock(qty);

				double subtotal = catalog[choice - 1].getPrice() * qty;
				double tax = subtotal * SALES_TAX_RATE;
				double total = subtotal + tax;

				System.out.println("\n=== ORDER RECEIPT ===");
				System.out.println("Item: " + catalog[choice - 1].getName());
				System.out.println("Quantity: " + qty + " | Unit Price: $" + catalog[choice - 1].getPrice());
				System.out.println("Subtotal: $" + subtotal);
				System.out.println("Tax (8.0%): $" + tax);
				System.out.println("TOTAL DUE: $" + total);
				System.out.println("Remaining stock: " + catalog[choice - 1].getStock());
				System.out.println("Thank you for shopping with us!");
			}
		}
	}
}