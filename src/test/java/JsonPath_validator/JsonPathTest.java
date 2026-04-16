package JsonPath_validator;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class JsonPathTest {
	
	@Test
	public void getallProductAPITest()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res=given().log().all()
		.when()
		.get("/products");
		
		res.prettyPrint();
		
		//fetch all ID's from json response
		
		List<Integer> idlist=JsonPath.read(res.asString(),"$..id");    // returns list of integer => retuns all id's
		
		for(int e:idlist)
		{
			System.out.println(e);
		}
		
		//fetch all rate >3
		List<Float> ratelist=JsonPath.read(res.asString(),"$..[?(@.rate>3)].rate"); 
		
		for(float e:ratelist)
		{
			System.out.println(e);
		}
		
		// give title and category all product whose price >100
		List<String> titleAndCatoryList=JsonPath.read(res.asString(),"$..[?(@.price>100)].[\"title\",\"category\"]");
		
	//	System.out.println(titleAndCatoryList);
		for(String s: titleAndCatoryList)
		{
			System.out.println(s);
		}
		
	}

}
