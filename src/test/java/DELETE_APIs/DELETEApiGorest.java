package DELETE_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DELETEApiGorest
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
	public void CreateUSer_UpdateUser_deleteAPI_API_chainingConcept()
	{
		
		UserPOJO ups=new UserPOJO("Manish", generateEmailId(), "male", "active");
			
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
		
		
		
		
		
		
		//after create fetch user details and check created data
		//fetch the user details using id   : GET api
		
				given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.when()
				.get("/public/v2/users/"+id)
				.then().log().all();
				
				
				
				
		// DELETE the user 
			
				String response=given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.when()
				.delete("/public/v2/users/"+id)
				.then().log().all()
				.assertThat().statusCode(204)
				.extract().statusLine();
		
				System.out.println(response);
				
				//after delete fetch user details and check deleted data
				//fetch the user details using id   : GET api
				
						given().log().all()
						.contentType(ContentType.JSON)
						.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
						.when()
						.get("/public/v2/users/"+id)
						.then().log().all();
						
						

	}
}
