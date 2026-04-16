package POST_API_gorestAPIs_chainingConcept;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.*;
import java.io.File;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import POJO_Classes.CreateUserGoRestAPICreditialsBodyData;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateUser_bodyWithPOJOclass_FetchUserDetails_Serialization_deserialization
{
	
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
	public void CreateUSer_API_chainingConcept()
	{
		CreateUserGoRestAPICreditialsBodyData cred=new CreateUserGoRestAPICreditialsBodyData("Radha","female",generateEmailId(),"active");
		
			
		//create a user : POST api
		given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.body(cred)                  //serialization
		.when()
		.post("/public/v2/users")
 		.then().log().all()
		.assertThat()
		.body("name",equalTo(cred.getName()))  
		.and()
		.body("email",equalTo(cred.getEmail()));
		
		
		
		
		
		
		
	
	}

	
}
