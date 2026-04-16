package BDDStyle_GETMethod;

import static io.restassured.RestAssured.given;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.*;

public class GetAPIMethod_pathParamter_dataProvider 
{

	@BeforeTest
	public void commoncode()
	{
		RestAssured.baseURI="https://gorest.co.in/";
	}
	
	@Test
	public void getSingleUsersDetails_pathParameter()
	{
		Response res=given().log().all()
		.pathParam("id",8219509)
		.when()
		.get("/public/v2/users/{id}");
		
		res.prettyPrint();
				
	}
	
	@DataProvider
	public Object[][] userdata()
	{
		Object obj[][]=new Object[3][2];
		
		obj[0][0]=8430462;
		obj[0][1]="Prasad Rana";
		
		obj[1][0]=8430460;
		obj[1][1]="Bhushan Butt";
		
		
		obj[2][0]=8430459;
		obj[2][1]="Gauraang Devar";
		
		return obj;
	}
	
	@Test(dataProvider = "userdata")
	public void getUsersDetails_pathParameter_DataDrivenTesting_UsingDataProvider(int userID,String name)
	{
		given().log().all()
		.pathParam("id",userID)
		.when()
		.get("/public/v2/users/{id}")
		.then()
		.assertThat().statusCode(200)
		.and()
		.assertThat().body("id",equalTo(userID))
		.and()
		.assertThat().body("name",equalTo(name));
				
	}
}
	
	

