package NonBDDStyle_GETMethod;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GET_API_callRequest 
{

	@Test
	public void getAllUSersTest_fakestoreapi()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		RequestSpecification request=RestAssured.given();
		
		Response res=request.get("/users"); 
		
		int statuscodevalue=res.statusCode();
		System.out.println("Response status code :"+statuscodevalue);
		
		
		//assertion
		Assert.assertEquals(statuscodevalue, 200);
		
		//status message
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
