package serialization_deserialization_pojoClass;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import POJO_Classes.CreateAuthTokenRestfulBookerCreditialBodyData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateAuth_token_bodydata_passed_via_POJO_class_serialization
{

	
	/**
	 * POJO  : plain old java object
	 * 
	 * Rules :
	 * 
	 * 1. This class can never be the parent class or child class or it can never extend any other class  (No inheritance )
	 * 2. This class will be independent class 
	 * 3. POJO work follow Encapsulation (private data and you can access those data via public methods) . it provides security to private data
	 * 
	 * 		3.1 for encapsulated class we should have below things
	 * 			=> private data members / variables
	 * 			=> parameterized constructor  (for object creation)
	 * 			=> public methods / public getter() and setter() methods
	 */
	
	
	

	@Test
	public void getBooking_Auth_token_using_POJOClass()
	{
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		CreateAuthTokenRestfulBookerCreditialBodyData cred=new CreateAuthTokenRestfulBookerCreditialBodyData("admin","password123");
		
		String tokenID=given().log().all()
		.contentType(ContentType.JSON)
		.body(cred)        //serialization
		.when()
		.post("/auth")
		.then()
		.assertThat().statusCode(200)
		.and()
		.extract().path("token");
		
		System.out.println("Token ID : "+tokenID);
	}

}
