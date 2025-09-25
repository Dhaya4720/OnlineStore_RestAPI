package testcases;

import pojo.Cart;

import routes.Routes;
import utils.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import java.util.List;

public class CartTests extends BaseClass {

	//1.Test to Fetch All the Cart
	@Test
	public void testGetAllCart() {
		
		given()
		.when()
			.get(Routes.GET_ALL_CARTS)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			;		
	}
	
	//2.Test To Fetch Cart By ID
	
	@Test
	public void testGetCartByID() {
		int cartid=configReader.getIntProperty("cartId");
		given()
			.pathParam("id", cartid)
		.when()
			.get(Routes.GET_CART_BY_ID)
		.then()
			.statusCode(200)
			.body("size()", equalTo(5))
			.body("id", equalTo(cartid));
	}
	
	//3.Test To Fetch Cart With Limit
	
	@Test
	public void testGetCartWithLimit() {
		int limit=configReader.getIntProperty("limit");
		given()
			.pathParam("limit", limit)
		.when()
			.get(Routes.GET_CARTS_WITH_LIMIT)
		.then()
			.statusCode(200)
			.body("size()", lessThanOrEqualTo(limit));
	}
	
	//4.Test To Cart IS Sorted Descending
	
	@Test
	public void testGetSortedCart() {
		
		Response response=given()
			.pathParam("sort", "desc")
		.when()
			.get(Routes.GET_CARTS_SORTED)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer>ID=response.jsonPath().getList("id");
		assertThat(isSortedDescending(ID),is(true));
	}
	
	//5.Test To Cart IS Sorted Ascending
	
		@Test
		public void testGetSortedCartAsc() {
			
			Response response=given()
				.pathParam("sort", "asc")
			.when()
				.get(Routes.GET_CARTS_SORTED)
			.then()
				.statusCode(200)
				.extract().response();
			
			List<Integer>ID=response.jsonPath().getList("id");
			assertThat(isSortedAscending(ID),is(true));
		}
		
		//6.Test to Fetch the cart by Date
		
		@Test
		public void testGetCartByDate() {
		String Start=configReader.getProperty("startdate");
		String End=configReader.getProperty("enddate");
			
			Response response=given()
				.pathParam("startdate", Start)
				.pathParam("enddate", End)
			.when()
				.get(Routes.GET_CARTS_BY_DATE_RANGE)
			.then()
				.statusCode(200)
				.extract().response();
			
			//Extracting List of cart Dates
			List<String>cartDate=response.jsonPath().getList("date");
			
			//Validate Cart Dates
			//;
			assertThat(validateCartDatesWithinRange(cartDate,Start,End),is(true));
			
		}
		
		//7.Test Fetch Cart By UserId
		
		@Test
		public void testGetCartByUserID() {
			
			int uid=configReader.getIntProperty("userId");
			
			given()
				.pathParam("userId", uid)
			.when()
				.get(Routes.GET_CARTS_BY_USER_ID)
			.then()
				.statusCode(200)
				.body("userId",everyItem(equalTo(uid)));
				
		}
		
		//8.Test Add Cart
		
		@Test
		public void testCreateCart() {
			int uid=configReader.getIntProperty("userId");
			Cart newcart=Payload.cartPayload(uid);
			
			given()
				.contentType(ContentType.JSON)
				.body(newcart)
			
			.when()
				.post(Routes.CREATE_CART)
			
			.then()
				.statusCode(201)
				.body("date", equalTo(newcart.getDate()))
				.body("id", notNullValue())
				.body("userId", equalTo(newcart.getUserId()))
				.body("products.size()", greaterThan(0));
		}
		
		//9.Test To Update Cart
		@Test
		public void testUpdateCart() {
			
			int cid=configReader.getIntProperty("cartId");
			int uid=configReader.getIntProperty("userId");
			Cart cart = Payload.cartPayload(uid);
			//UserId is for required for (creating payload)cartpayload But Cart Id Is Required for Updating the cart		
			given()
				.body(cart)
				.pathParam("id", cid)
				.contentType(ContentType.JSON)
			.when()
				.put(Routes.UPDATE_CART)
		
			.then()
				.statusCode(200)
				//.body("date", equalTo(cart.getDate()))
				.body("id", equalTo(cid))
				.body("products.size()", lessThanOrEqualTo(3));
		}
		
		//10.Test To Delete The User
			
		@Test
				public void testDeleteCart() {
					
					int cid=configReader.getIntProperty("cartId");
					
					given()
						.pathParam("id", cid)
					.when()
						.put(Routes.DELETE_CART)
				
					.then()
						.statusCode(200);
				}
}
