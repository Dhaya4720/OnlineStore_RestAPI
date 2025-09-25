package testcases;

import pojo.User;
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

public class UserTests extends BaseClass {

	
	//1.Test to Fetch All the User
	@Test
	public void testGetAllUser() {
		
		given()
		
		.when()
			.get(Routes.GET_ALL_USERS)
		
		.then()
			.statusCode(200)
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0));
	}
	
	//2.Test to Fetch the User By Id
	@Test
	public void testGetUserById() {
		
		int userid =configReader.getIntProperty("userId");
		
		given()
			.pathParam("id", userid)
		
		.when()
			.get(Routes.GET_USER_BY_ID)
		.then()
			.statusCode(200)
			.contentType(ContentType.JSON)
			.body("id",equalTo(userid));
	}
	
	//3.Test Fetch a Limited Number of User
		@Test
		public void testGetUserWithLimit() {
					
			int limit = configReader.getIntProperty("limit");
			
			given()
				.pathParam("limit", limit)
			.when()
				.get(Routes.GET_USERS_WITH_LIMIT)
			.then()
				.statusCode(200)
				.contentType(ContentType.JSON)
				.body("size()",equalTo(limit));
		}
		
		//4.Test Fetch a Sorted User
				@Test
				public void testGetSortedUserDesc() {
							
					Response response =given()
						.pathParam("sort", "desc")
					.when()
						.get(Routes.GET_USERS_SORTED)
					.then()
						.statusCode(200)
						.contentType(ContentType.JSON)
						.extract().response();
					
					List<Integer> ID =response.jsonPath().getList("id");
					assertThat(isSortedDescending(ID),is(true));
				}
				
		//5.Test to Add user
				@Test
				public void testCreateUser() {
					
					User newuser =Payload.userPayload();
					
					int id=given()
						.contentType(ContentType.JSON)
						.body(newuser)
					
					.when()
						.post(Routes.CREATE_USER)
					.then()
						.statusCode(201)
						.contentType(ContentType.JSON)
						.extract().response().jsonPath().getInt("id");
					
					System.out.println("Genrated User ID===>"+id);	
				}
				
				//6.Test to Update user
				@Test
				public void testUpdateUser() {
					
					User Update =Payload.userPayload();
					int Id = configReader.getIntProperty("userId");
					
					given()
						.contentType(ContentType.JSON)
						.pathParam("id", Id)
						.body(Update)
					
					.when()
						.put(Routes.UPDATE_USER)
					.then()
						.statusCode(200)
						.contentType(ContentType.JSON)
						.body("username", equalTo(Update.getUsername()));
							
				}
		//7.Test To Delete User
				@Test
				public void testDeleteUser() {
					int Id = configReader.getIntProperty("userId");
					
					given()
						.pathParam("id", Id)
					.when()
						.delete(Routes.DELETE_USER)
					.then()
						.statusCode(200);
				}
}
