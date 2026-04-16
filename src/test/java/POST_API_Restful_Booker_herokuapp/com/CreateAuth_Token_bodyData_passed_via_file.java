package POST_API_Restful_Booker_herokuapp.com;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateAuth_Token_bodyData_passed_via_file 
{
	
	@Test
	public void getBooking_Auth_token_using_JSONFile()
	{
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		File fp=new File("src/test/resources/data/basicAuth.json");
		
		String tokenID=given().log().all()
		.contentType(ContentType.JSON)
		.body(fp)
		.when()
		.post("/auth")
		.then()
		.assertThat().statusCode(200)
		.and()
		.extract().path("token");
		
		System.out.println("Token ID : "+tokenID);
	}

}
