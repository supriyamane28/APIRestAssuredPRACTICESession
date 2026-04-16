package SpecificationConcept;

import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

public class RequestSpecBuilderTest 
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
	
	
	@Test
	public void getuser_with_Request_spec()
	{
				
		given().log().all()
		.spec(getuser_Requestspec())
		.when()
		.get("/public/v2/users")
		.then().log().all()
		.assertThat().statusCode(200);
		
	}
	
	
	@Test
	public void getUser_queryParam_with_Request_spec()
	{
		given().log().all()
		.queryParam("name","Prasad Rana")
		.queryParam("status","active")
		.spec(getuser_Requestspec())
		.when()
		.get("/public/v2/users")
		.then().log().all()
		.assertThat().statusCode(200);
	}

}
