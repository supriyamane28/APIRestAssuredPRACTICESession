package BDDStyle_GETMethod;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.List;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetAPIMethod_QueryParamater 
{

	@BeforeTest
	public void commoncode()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
	}
	
	
	
	
	@Test
	public void getAllproductsFakeStoreApi_queryparam()
	{
		//RestAssured.baseURI="https://fakestoreapi.com";     this code used in common code @beforetest
		
		given().log().all()
		.queryParam("limit", 5)
		.when()
		.get("/products")
		.then().log().all()
		.assertThat().statusCode(200)
		.and()
		.assertThat().contentType(ContentType.JSON)
		.and()
		.assertThat().statusLine("HTTP/1.1 200 OK")
		.and()
		.assertThat().header("x-powered-by","Express")
		.and()
		.body("$.size()",equalTo(5));
		
	}
	
	@Test
	public void getAllproductsFakeStoreApi_extractBodyResponse()
	{
		//RestAssured.baseURI="https://fakestoreapi.com";     this code used in common code @beforetest
		
		Response res=given().log().all()
		.queryParam("limit", 5)
		.when()
		.get("/products");
		
		
		res.prettyPrint();     //display entrire response
		
		JsonPath js=res.jsonPath();
		int firstID=js.getInt("[0].id");
		System.out.println("First ID is : "+firstID);
		
		
		String firsttitle=js.getString("[0].title");
		System.out.println("First Title is : "+firsttitle);
		
		
		float firstRateRating=js.getFloat("[0].rating.rate");
		System.out.println("First ID's rating rate is : "+firstRateRating);
		
		
		int statuscode=res.getStatusCode();
		System.out.println("status code is : "+statuscode);
		
		String resBody=res.getBody().asString();
		System.out.println("Response body :"+resBody);
				
		
	}
	
	//to fetch all data of same variable fields like all ID's , title .... of response
	
	@Test
	public void getAllproductsFakeStoreApi_extractBodyResponse_jsonArrayFormat()   //json Array => [ { },{ }, { } ]
	{
		//RestAssured.baseURI="https://fakestoreapi.com";     this code used in common code @beforetest
		
		Response res=given().log().all()
		.queryParam("limit", 5)
		.when()
		.get("/products");
		
		
		res.prettyPrint();     //display entrire response
		
		JsonPath js=res.jsonPath();
		
		List<Integer> listID=js.getList("id");
		
		List<String> listTitle=js.getList("Title");
		
		List<Float> listRatingRate=js.getList("rating.rate");
		
		List<Integer> listRatingCount=js.getList("rating.count");
		
		//1st way to print 
		System.out.println("List of all ID : "+listID);
		System.out.println("List of all Title : "+listTitle);
		System.out.println("List of all Rating rate : "+listRatingRate);
		System.out.println("List of all Rating Count : "+listRatingCount);
		
		//2nd way to print
		for(int i=0;i<listID.size();i++)
		{
			int ID=listID.get(i);			
			String Title=listTitle.get(i);
			Float rate=listRatingRate.get(i);
			int count=listRatingCount.get(i);
			
			
			System.out.println("id :"+ID +"title: "+Title +"rate : "+rate +"count : "+count);
		}
		
		
	}

	}
	
	

