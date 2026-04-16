package NonBDDStyle_GETMethod;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GET_API_QueryParamater {
	
	RequestSpecification request;
	@BeforeTest
	public void commoncode_getweatherAPItest()
	{
		RestAssured.baseURI="http://api.weatherapi.com";
		
		 request=RestAssured.given().log().all(); // log all
	}
	
	@Test
	public void weatherapiTest_queryParameter()
	{
//        RestAssured.baseURI="http://api.weatherapi.com";
//		
//		RequestSpecification request=RestAssured.given().log().all(); // log all
//		
		//adding query parameter
		request.queryParam("key", "9fe9bff18ab647fd90190728260903");
		request.queryParam("q","London");
		request.queryParam("aqi","no");
		
		// prints full API URL
				request.log().uri();
				
				
		Response res=request.get("/v1/current.json");
		
		 
		
		int statuscodevalue=res.statusCode();
		System.out.println("Response status code :"+statuscodevalue);
		
		
		//assertion
		Assert.assertEquals(statuscodevalue, 200);
		
		String resmessage=res.statusLine();
		System.out.println("Res message :"+resmessage);
		
		//fetch and print entire body  1st way
		res.prettyPrint();
		
		System.out.println("******");
		//fetch and print entire body  2nd  way
		System.out.println(res.asString());
		
		
		System.out.println("******");
		String resHeadervalue=res.header("Content-Type");
		System.out.println("Response header content type value :"+resHeadervalue);
		
		
		System.out.println("******");
		Headers headerNames=res.headers();
		System.out.println("All header list : "+headerNames);
		
		//fetch header list
		System.out.println("******");
		List<Header>headerlist=res.headers().asList();
		//System.out.println("size of headers : "+headerlist);
		for (Header i:headerlist)
		{
			System.out.println(i.getName()+":"+i.getValue());
		}
		
		
	}
	
	
	@Test
	public void weatherapiTest_queryParameter_usingHashmap()
	{
//        RestAssured.baseURI="http://api.weatherapi.com";
//		
//		RequestSpecification request=RestAssured.given().log().all(); // log all
//		
//		//adding query parameter
//		request.queryParam("key", "9fe9bff18ab647fd90190728260903");
//		request.queryParam("q","London");
//		request.queryParam("aqi","no");
//		
		Map<String,String> querymap=new HashMap<String,String>();
		querymap.put("key", "9fe9bff18ab647fd90190728260903");
		querymap.put("q","London");
		querymap.put("aqi","no");
		
		request.queryParams(querymap);
		
		// prints full API URL
				request.log().uri();
				
				
		Response res=request.get("/v1/current.json");
		
		 
		
		int statuscodevalue=res.statusCode();
		System.out.println("Response status code :"+statuscodevalue);
		
		
		//assertion
		Assert.assertEquals(statuscodevalue, 200);
		
		String resmessage=res.statusLine();
		System.out.println("Res message :"+resmessage);
		
		//fetch and print entire body  1st way
		res.prettyPrint();
		
		System.out.println("******");
		//fetch and print entire body  2nd  way
		System.out.println(res.asString());
		
		
		System.out.println("******");
		String resHeadervalue=res.header("Content-Type");
		System.out.println("Response header content type value :"+resHeadervalue);
		
		
		System.out.println("******");
		Headers headerNames=res.headers();
		System.out.println("All header list : "+headerNames);
		
		//fetch header list
		System.out.println("******");
		List<Header>headerlist=res.headers().asList();
		//System.out.println("size of headers : "+headerlist);
		for (Header i:headerlist)
		{
			System.out.println(i.getName()+":"+i.getValue());
		}
		
		
	}

}
