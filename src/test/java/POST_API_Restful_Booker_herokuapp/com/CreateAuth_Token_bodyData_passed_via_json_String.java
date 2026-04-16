package POST_API_Restful_Booker_herokuapp.com;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateAuth_Token_bodyData_passed_via_json_String 
{
	
	@Test
	public void getBooking_Auth_token_using_JSON_String()
	{
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		String tokenID=given().log().all()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "    \"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"\r\n"
				+ "}")
		.when()
		.post("/auth")
		.then()
		.assertThat().statusCode(200)
		.and()
		.extract().path("token");
		
		System.out.println("Token ID : "+tokenID);
	}

}
