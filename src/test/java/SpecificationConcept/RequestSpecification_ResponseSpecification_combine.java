package SpecificationConcept;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RequestSpecification_ResponseSpecification_combine 
{

	public static RequestSpecification getuser_Requestspec()
	{
		RequestSpecification request=new RequestSpecBuilder()
				.setBaseUri("https://gorest.co.in/")
				.addHeader("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.setContentType(ContentType.JSON)
				.build();
		
		return request;
	}

	public static ResponseSpecification getUser_test_200_ok()
	{
		ResponseSpecification response=new ResponseSpecBuilder()
		.expectContentType(ContentType.JSON)
		.expectStatusCode(200)
		.expectHeader("Server" , "cloudflare")
		.build();
		
		return response;
	}
	
	@Test
	public void getuser_conbine_requestspec_responsespec()
	{
				
		given().log().all()
		.spec(getuser_Requestspec())
		.when()
		.get("/public/v2/users")
		.then().log().all()
		.spec(getUser_test_200_ok());
		
	}

	
}
