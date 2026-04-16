package PUT_PATCHAPIs;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdatePUTAndPATCHApiGorest
{
	// POJO class : USerPOJO
	
	public static String generateEmailId()
	{
		String email= "api-"+Math.random()+"@test.com";
		return email;
	}

@BeforeTest
public void commoncode()
{
	RestAssured.baseURI="https://gorest.co.in";
}
	
	
	@Test
	public void CreateUSer_UpdateUser_API_chainingConcept()
	{
		
		UserPOJO ups=new UserPOJO("Sonali", generateEmailId(), "female", "inactive");
			
		//create a user : POST api
		Response res=given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")        
				.body(ups)    //serialization
				.when()  
				.post("/public/v2/users");
		
		res.prettyPrint();
		
		int id=res.path("id");
		System.out.println("Created ID is : "+id);
		
		
		
		// Update user details using PUT api
		
		/**
		 * // with the help of same object of POJO class we can update date .
		//	becoz pojo class having getter setter methods. 
		//	getter () used for fetch the data of field
		//	setter() used for set/update data of field
		 */
		
		ups.setEmail(generateEmailId());
		ups.setName("Sonali Sharma");
		ups.setStatus("active");
		
		Response updateRes=given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.body(ups)       
		.when()
		.put("/public/v2/users/"+id);
		
		
		updateRes.prettyPrint();
		
		
		//after update fetch user details and check updated data
		//fetch the user details using id   : GET api
		
				given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.when()
				.get("/public/v2/users/"+id)
				.then().log().all();
				
		

	}
}
