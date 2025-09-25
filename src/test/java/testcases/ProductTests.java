package testcases;

import pojo.Product;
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

public class ProductTests extends BaseClass {

	// 1.Test To retrieve All the Products
	
	@Test
	public void testGetAllProducts() {
				
				given()

				.when()
					.get(Routes.GET_ALL_PRODUCTS)

				.then()
					.statusCode(200)
					.body("size()", greaterThan(0))
//			.extract().response().body()
		;
	}

	// 2.Test to Retrieve a Single Product By ID
	
	@Test
	public void testGetSingleProductById() {

		int productId = configReader.getIntProperty("productId");

		given().pathParam("id", productId)

				.when()
					.get(Routes.GET_PRODUCT_BY_ID)

				.then()
					.statusCode(200)
					;
					
	}

	// 3.Test to Retrieve the Limited Number of Products

	@Test
	public void testGetLimitedProduct() {

		int limit = configReader.getIntProperty("limit");
		
				given()
					.pathParam("limit", limit)

				.when()
					.get(Routes.GET_PRODUCTS_WITH_LIMIT)

				.then()
					.statusCode(200)
					.body("size()", equalTo(limit));
	}

	// 4.Test to Retrieve products Sorted in Descending Order

	@Test
	public void testSortedProducts() {

		Response response=given()
							.pathParam("sort","desc")

				.when()
					.get(Routes.GET_PRODUCTS_SORTED)

				.then()
					.statusCode(200)
					.extract().response();
		
			List <Integer> proid =response.jsonPath().getList("id",Integer.class);//->>>get list will return in string again have to use parseinteger to convert instead get list have two parameter Integer.class to have all int
			assertThat(isSortedDescending(proid),is(true));
			
	}
	
	// 5.Test to Retrieve products Sorted in Ascending Order
	
	@Test
	public void testSortedProductsAsc() {

		Response response=given()
							.pathParam("sort","asc")

				.when()
					.get(Routes.GET_PRODUCTS_SORTED)

				.then()
					.statusCode(200)
					.extract().response();
		
			List <Integer> proid =response.jsonPath().getList("id",Integer.class);//->>>get list will return in string again have to use parseinteger to convert instead get list have two parameter Integer.class to have all int
			assertThat(isSortedAscending(proid),is(true));
			
	}
	
	//6.Test to get All Categories
	
	@Test
	public void testGetAllCategories() {
		given()
		.when()
			.get(Routes.GET_ALL_CATEGORIES)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
		;
	}
	
	//7.Test to Get Products By Category
	
	@Test
	public void testGetProductByCategory() {
		String cate =configReader.getProperty("category");
		given()
			.pathParam("category", cate)
		.when()
			.get(Routes.GET_PRODUCTS_BY_CATEGORIES)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.body("category", everyItem(notNullValue()))
			.body("category", everyItem(equalTo(cate)))
		;
	}
	
	//8.Add New Product
	
	@Test
	public void testAddNewProduct() {
	Product	newPro =Payload.productPayload();
	
	int productId=given()
		.contentType(ContentType.JSON)
		.body(newPro)
	.when()
		.post(Routes.CREATE_PRODUCT)
	.then()
		.statusCode(201)
		.body("id",notNullValue())
		.body("title", equalTo(newPro.getTitle()))
		.extract().response().jsonPath().getInt("id");//-->Extracting Id From response Body
	
		System.out.println(productId);
	}
	
	//9.Test to Update An Existing Product
	
	@Test
	public void testUpdate() {
		
		int productId = configReader.getIntProperty("productId");
		Product	Updatepayload =Payload.productPayload();
		
		given()
			.pathParam("id", productId)
			.contentType(ContentType.JSON)
			.body(Updatepayload)

		.when()
			.put(Routes.UPDATE_PRODUCT)
		.then()
			.statusCode(200)
			.body("title", equalTo(Updatepayload.getTitle()))
		;
	}
	
	//10.Test to Delete a Product
	
	@Test
	public void testDeleteProduct() {
		int productId = configReader.getIntProperty("productId");
		
		given()
		.pathParam("id", productId)

	.when()
		.delete(Routes.DELETE_PRODUCT)
	.then()
		.statusCode(200);
	}
		
}
