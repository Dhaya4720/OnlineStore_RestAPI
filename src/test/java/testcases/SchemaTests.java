package testcases;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;

public class SchemaTests extends BaseClass {

	//1.Test to Verify The Product Schema
	
	@Test
	public void testProductSchema() {
		
		int pid= configReader.getIntProperty("productId");
		
		given()
			.pathParam("id", pid)
		
		.when()
			.get(Routes.GET_PRODUCT_BY_ID)
		
		.then()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json"));
			//.body(JsonSchemaValidator.matchesJsonSchema(".\\src\\test\\resources\\productSchema.json"));//-->different Way to Validate Schema
	}
	
	//2.Test to Verify the User Schema
	
	@Test
	public void testUserSchema() {
		
		int uid = configReader.getIntProperty("userId");
		
		given()
			.pathParam("id", uid)
		.when()
			.get(Routes.GET_USER_BY_ID)
		.then()
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
	}
	
	//3.Test to Verify The Cart Schema
	
	@Test
	public void testCartSchema() {
		
		int cid = configReader.getIntProperty("cartId");
		
		given()
			.pathParam("id", cid)
		.when()
			.get(Routes.GET_CART_BY_ID)
		.then()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json"));
	}
}
