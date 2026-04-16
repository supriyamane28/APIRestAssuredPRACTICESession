package POST_OAuth_2_AmadeusAPICollection_chainingConcept;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.*;
import java.io.File;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class OAuth2Test
{

@BeforeTest
public void commoncode()
{
	RestAssured.baseURI="https://test.api.amadeus.com/";
}
	
	
	@Test
	public void auth2_API_chainingConcept()
	{
		//hit the POST Api method and from response you will take access token
		
		String authtoken=given().log().all()
		.contentType(ContentType.URLENC)
		.formParam("grant_type", "client_credentials")
		.formParam("client_id", "ZZz9cIK87LwzxcW5K9Ae8TKDDcSHqwx4")
		.formParam("client_secret", "LDDxRGUeA4ExrTPn")
		.when()
		.post("/v1/security/oauth2/token")
		.then()
		.assertThat().statusCode(201)
		.and()
		.extract().path("access_token");
		
		System.out.println("Access token is : "+authtoken);
		
		
		//fetch the flight details
		given().log().all()
		.header("Authorization","Bearer "+authtoken)
		.queryParam("origin","PAR")
		.queryParam("maxprice", 200)
		.when()
		.get("/v1/shooping/flight-destinations")
		.then().log().all()
		.assertThat().statusCode(200)
		.and()
		.body("data[0].price.total", equalTo("102.68"));

		
	}

	
}
