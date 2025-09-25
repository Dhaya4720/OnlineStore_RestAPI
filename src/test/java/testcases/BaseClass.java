package testcases;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import routes.Routes;
import utils.ConfigReader;

public class BaseClass {

	ConfigReader configReader;

	// For loogging
	RequestLoggingFilter requestLoggingFilter;
	ResponseLoggingFilter responseLoggingFilter;

	@BeforeClass
	public void setup() throws FileNotFoundException {

		RestAssured.baseURI = Routes.BASE_URL;// ---->Static Class Comes From the Rest Assured Class

		configReader = new ConfigReader();

		// Steup for logging
		FileOutputStream fos = new FileOutputStream(".\\logs\\test_logging.txt");
		PrintStream log = new PrintStream(fos, true);
		requestLoggingFilter = new RequestLoggingFilter(log);
		responseLoggingFilter = new ResponseLoggingFilter(log);

		// in-built Method from the RestAssured
		RestAssured.filters(requestLoggingFilter, responseLoggingFilter);
	}

	// Helper method to check dates fall within the specified range

	public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	public boolean validateCartDatesWithinRange(List<String> cartDates, String startDate, String endDate) {

		LocalDate start = LocalDate.parse(startDate, FORMATTER);

		LocalDate end = LocalDate.parse(endDate, FORMATTER);

		for (String dateTime : cartDates) {
			LocalDate cartDate = LocalDate.parse(dateTime.substring(0, 10), FORMATTER);
			if (cartDate.isBefore(start) || cartDate.isAfter(end)) {
				return false; // Immediately return false if any cart date is out of range
			}
		}
		return true; // All dates are within range
	}

	// User Defined method to Check If list is Sorted in Desc
	boolean isSortedDescending(List<Integer> list) {
		for (int i = 0; i < list.size() - 1; i++) {
			if (list.get(i) < list.get(i + 1)) {
				return false;
			}
		}
		return true;
	}

	// User Defined method to Check If list is Sorted in Asc
	boolean isSortedAscending(List<Integer> list) {
		for (int i = 0; i < list.size() - 1; i++) // ---if we don't use size()-1 the down it will come index out bound
		{
			if (list.get(i) > list.get(i + 1)) {
				return false;
			}
		}
		return true;
	}
}
