package payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.Geolocation;
import pojo.Login;
import pojo.Name;
import pojo.Product;
import pojo.User;

public class Payload {

	private static final Faker fake = new Faker();

	private static final String categories[] = { "Clothing", "Books", "Cosmetics", "Electronics" };

	// Product
	public static Product productPayload() {
		String title = fake.commerce().productName();
		Double price = Double.parseDouble(fake.commerce().price(45.0, 56.0));
		String description = fake.lorem().sentence();
		String image = "https://i.pravatar.cc/100";
		String category = categories[fake.number().numberBetween(0, categories.length)];
		return new Product(title, price, description, image, category);
	}

	// User

	public static User userPayload() {

		// Basic fields
		String email = fake.internet().emailAddress();
		String username = fake.name().username();
		String password = fake.internet().password();
		String phone = fake.phoneNumber().cellPhone();

		// Name object
		String firstName = fake.name().firstName();
		String lastName = fake.name().lastName();
		Name name = new Name(firstName, lastName);

		// Geolocation object
		String lat = fake.address().latitude();
		String _long = fake.address().longitude();
		Geolocation geo = new Geolocation(lat, _long);

		// Address object
		String city = fake.address().city();
		String street = fake.address().streetName();
		int number = fake.number().numberBetween(1, 999);
		String zipcode = fake.address().zipCode();
		Address address = new Address(city, street, number, zipcode, geo);

		// Return User object
		return new User(email, username, password, name, address, phone);

	}

	// Cart
	public static Cart cartPayload(int userId) {

		SimpleDateFormat outputformat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
		String date = outputformat.format(new Date());
		// Date date = fake.date().past(30, java.util.concurrent.TimeUnit.DAYS);
		// Within last 30 days

		// Create a list of fake CartProduct objects
		List<CartProduct> products = new ArrayList<>();
		// Adding One Random Product
		int productId = fake.number().numberBetween(1, 100);
		int quantity = fake.number().numberBetween(1, 11);
		products.add(new CartProduct(productId, quantity));

//	        int numberOfItems = fake.number().numberBetween(1, 3); // Number of products in the cart
//	        for (int i = 0; i < numberOfItems; i++) {
//	            int productId = fake.number().numberBetween(1, 100);
//	            int quantity = fake.number().numberBetween(1, 10);
//	            products.add(new CartProduct(productId, quantity));
//	        }

		return new Cart(userId, date, products);
	}

	// login
	public static Login loginpayload() {
		String username = fake.name().username();
		String password = fake.internet().password();
		return new Login(username, password);
	}
}