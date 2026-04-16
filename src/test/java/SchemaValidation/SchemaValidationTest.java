package SchemaValidation;

import static io.restassured.RestAssured.given;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidationTest
{

	public static String generateEmailId()
	{
		String email= "api-"+Math.random()+"@test.com";
		return email;
	}

@BeforeTest
public void commoncode()
{
	RestAssured.baseURI="https://gorest.co.in";
}
	
	
	@Test
	public void CreateUSer_UpdateUser_API_chainingConcept()
	{
		
		UserPOJO ups=new UserPOJO("Sonali", generateEmailId(), "female", "inactive");
			
		//create a user : POST api
		given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")        
				.body(ups)    //serialization
				.when()  
				.post("/public/v2/users")
				.then()
				.assertThat().body(matchesJsonSchemaInClasspath("CreateUserGoRestAPI.json"));
		
	}

}
