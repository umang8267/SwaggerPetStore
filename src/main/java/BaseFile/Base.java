package BaseFile;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import Utils.ConfigReader;

public class Base {

	 public Base() {
		 ConfigReader.loadProperties(); // Load properties
	        RestAssured.baseURI = ConfigReader.get("base.url"); // Set base URI globally
	    }
}
