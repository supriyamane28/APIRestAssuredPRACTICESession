package SpecificationConcept;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.*;

public class ResponseSpecBuilderTest 
{
	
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
	public void getuser_test_response_200_ok()
	{
		RestAssured.baseURI="https://gorest.co.in/";
		
		
		given().log().all()
		.pathParam("id",8430462)
		.when()
		.get("/public/v2/users/{id}")
		.then()
		.spec(getUser_test_200_ok());
		
	}
	
	
	
	public static ResponseSpecification getUser_test_401_Auth_failed()
	{
		ResponseSpecification response=new ResponseSpecBuilder()
		.expectStatusCode(401)
		.expectHeader("Server" , "cloudflare")
		.build();
		
		return response;
	}
	

	@Test
	public void getuser_test_response_401_authFailed()
	{
		RestAssured.baseURI="https://gorest.co.in/";
		
		
		given().log().all()
		.header("Authorization", "Bearer cf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.pathParam("id",8430462)
		.when()
		.get("/public/v2/users/{id}")
		.then()
		.spec(getUser_test_401_Auth_failed());
		
	}

	public static ResponseSpecification getUser_test_200_ok_body()
	{
		ResponseSpecification response=new ResponseSpecBuilder()
		.expectContentType(ContentType.JSON)
		.expectStatusCode(200)
		.expectHeader("Server" , "cloudflare")
		.expectBody("$.size()",equalTo(10))
		.build();
		
		return response;
	}
	

	@Test
	public void getuser_test_response_200_ok_BODY()
	{
		RestAssured.baseURI="https://gorest.co.in/";
		
		
		given().log().all()
		.when()
		.get("/public/v2/users/")
		.then()
		.spec(getUser_test_200_ok_body());
		
	}
}
