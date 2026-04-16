package BDDStyle_GETMethod;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetAPIMethod 
{

	@BeforeTest
	public void commoncode()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
	}
	
	
	@Test
	public void getAllUsersDetailsFakeStoreApi()
	{
		given()
		.when().get("/users")
		.then()
		.assertThat().statusCode(200)
		.and()
		.assertThat().contentType(ContentType.JSON)
		.and()
		.assertThat().statusLine("HTTP/1.1 200 OK")
		.and()
		.assertThat().header("Server","cloudflare");
		
	}
	
	@Test
	public void getAllproductsFakeStoreApi()
	{
		//RestAssured.baseURI="https://fakestoreapi.com";     this code used in common code @beforetest
		
		given().log().all()
		.when()
		.get("/products")
		.then().log().all()
		.assertThat().statusCode(200)
		.and()
		.assertThat().contentType(ContentType.JSON)
		.and()
		.assertThat().statusLine("HTTP/1.1 200 OK")
		.and()
		.assertThat().header("x-powered-by","Express");
		
	}
	
	
	
	//different way to do assertion  using Matchers Library . import it
	// import this :     import static org.hamcrest.Matcher.*;
	@Test 
	public void getAllproductsFakeStoreApi_differentWayAssertion_usingMatchersLibrary()
	{
		//RestAssured.baseURI="https://fakestoreapi.com";     this code used in common code @beforetest
		
		given().log().all()
		.when()
		.get("/products")
		.then().log().all()
		.assertThat().statusCode(200)
		.and()
		.assertThat().contentType(ContentType.JSON)
		.body("$.size()",equalTo(20))
		.and()
		.body("id", is(notNullValue()))
		.and()
		.body("status",hasItem("Mens Cotton Jacket"));
	}
	
	
	@Test
	public void getsingleUser_extractBody_singleObject_jsonObject()     // jsonObject =>   { }
	{
		Response res=given().log().all()
		.when().get("/users/8219509");
		
		res.prettyPrint();   //display entire response
		
		JsonPath js=res.jsonPath();
		
		String email=js.getString("email");
	   int ID=js.getInt("id");
	   
	   System.out.println("ID:" +ID);
	   System.out.println("Email : "+email);
				
	}
	
	
	
	
	//Direct way to extract the body data using extract(). but at a time we can fetch only one data from response
	@Test
	public void getsingleUser_extractBody_singleObject_jsonObject_directExtractMethod()     // jsonObject =>   { }
	{
		
		// 1st way to extract data : here we can fetch 1 data at a time
		
//		String emaildata=given().log().all()
//		.when().get("/users/8219509")
//		.then()		
//		.extract().path("email");
//				System.out.println(emaildata);
		
		
		// 2nd way to extract data : here we can fetch all data 
		Response res=given().log().all()
		.when().get("/users/8219509")
		.then()
		.extract().response();
		
		int ID=res.path("id");
		String emaildataa=res.path("email");
		
		System.out.println("ID : "+ID+"Email : "+emaildataa);
				
	}
	
}
