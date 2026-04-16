package POST_API_gorestAPIs_chainingConcept;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.*;
import java.io.File;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateUser_bodyWithjsonFile_FetchUserDetails
{

@BeforeTest
public void commoncode()
{
	RestAssured.baseURI="https://gorest.co.in";
}
	
	
	@Test
	public void CreateUSer_API_chainingConcept()
	{
		
		
		File fp=new File("src/test/resources/data/AddUser_gorest_API_POST_method.json");
		
		
		//create a user : POST api
		int id=given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.body(fp)
		.when()
		.post("/public/v2/users")
		.then().log().all()
		.assertThat().statusCode(201)
		.and()
		.body("name", equalTo("krishna"))
		.and()
		.extract().path("id");
		
		System.out.println("ID : "+id);
		
		
		//fetch the user details using id   : GET api
		
		given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.when()
		.get("/public/v2/users/"+id)
		.then().log().all()
		.assertThat().statusCode(200)
		.and()
		.body("name", equalTo("krishna"))
		.and()
		.body("id",equalTo(id));
		
	}

	
}
