package AuthorizationTechniques_API;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class AuthTest 
{

	//JWT
	@Test
	public void auth_JWT()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		String textdata="{\r\n"
				+ "  \"username\": \"mor_2314\",\r\n"
				+ "  \"password\": \"83r5^_\"\r\n"
				+ "}";
		
		
		String tokenid=given().log().all()
		.contentType(ContentType.JSON)
		.body(textdata)
		.when()
		.post("/auth/login")
		.then()
		.extract().path("token");
		
		System.out.println("JWT token is : "+tokenid);
		
		String splitdata[]=tokenid.split("\\.");   // in java >> .(dot) oprator is present so while converting into string use \\
		
		
		System.out.println("Header is : "+splitdata[0]);
		System.out.println("Payload is : "+splitdata[1]);
		System.out.println("Signature is : "+splitdata[2]);
	}
	
	// Basic Auth
	@Test
	public void auth_basic()
	{
		RestAssured.baseURI="https://the-internet.herokuapp.com";
		
		
		Response res=given().log().all()
		.auth().basic("admin","admin")		
		.when()
		.get("/basic_auth");
		
		res.prettyPrint();
		
	}
	
	// preemptive Basic Auth  => highly secure
		@Test
		public void preemptive_auth_basic()
		{
			RestAssured.baseURI="https://the-internet.herokuapp.com";
			
			
			Response res=given().log().all()
			.auth().preemptive().basic("admin","admin")		
			.when()
			.get("/basic_auth");
			
			res.prettyPrint();
			
		}
		
		
		
		// digest Basic Auth
				@Test
				public void digest_auth_basic()
				{
					RestAssured.baseURI="https://the-internet.herokuapp.com";
					
					
					Response res=given().log().all()
					.auth().digest("admin","admin")		
					.when()
					.get("/basic_auth");
					
					res.prettyPrint();
					
				}
}
