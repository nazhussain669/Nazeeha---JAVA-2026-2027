package javaPack;

public class Product {

	private String name;
	private double price;
	private String category;
	private int stock;

	public Product() {
		this.name = "Unknown Item";
		this.price = 0.00;
		this.category = "General";
		this.stock = 0;
	}

	public Product(String name, double price) {
		this.name = name;
		this.price = price;
		this.category = "General";
		this.stock = 10;
	}

	public Product(String name, double price, String category, int stock) {
		this.name = name;
		this.price = price;
		this.category = category;
		this.stock = stock;
	}

	public String getName() {
		return this.name;
	}

	public double getPrice() {
		return this.price;
	}

	public String getCategory() {
		return this.category;
	}

	public int getStock() {
		return this.stock;
	}

	public void reduceStock(int quantity) {
		this.stock = this.stock - quantity;
	}

	public String toString() {
		return this.name + " | " + this.category + " | $" + this.price + " | Stock: " + this.stock;
	}
}