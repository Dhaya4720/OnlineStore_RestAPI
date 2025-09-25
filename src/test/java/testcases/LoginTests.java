package testcases;

import pojo.Login;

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

public class LoginTests extends BaseClass {

	// Test to login Validation

	@Test
	public void testloginverification() {
		String username = configReader.getProperty("username");
		String password = configReader.getProperty("password");
		Login newlogin = new Login(username, password);

		given()
			.contentType(ContentType.JSON).body(newlogin)
		.when()
			.post(Routes.LOGIN)
		.then()
			.statusCode(201)
			.body("token", notNullValue());
	}

	// 2.Test to Invalid Validation

	@Test
	public void testInvalidUserlogin() {
		Login newlogin = Payload.loginpayload();

		given()
			.contentType(ContentType.JSON)
			.body(newlogin)
		.when()
			.post(Routes.LOGIN)
		.then()
			.statusCode(401)
			.body(equalTo("username or password is incorrect"));
	}

}
