package pojo;

import java.util.Date;
import java.util.List;

public class Cart {

	private int userId;
	private String date;
	private List<CartProduct> products;// --> product has multiple product in array so we use List CartProduct Type if
										// this is Object field the we Don't use list

	// Parameterized Constructor
	public Cart(int userId, String date, List<CartProduct> products) {
		this.userId = userId;
		this.date = date;
		this.products = products;
	}

	// Getters & Setters
	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public List<CartProduct> getProducts() {
		return products;
	}

	public void setProducts(List<CartProduct> products) {
		this.products = products;
	}
}
