package serialization_deserialization_POJO_Lombok;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO_Classes.UserPOJO;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserPOJOLombok 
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
				
				UserPOJO user=new UserPOJO("Ram",generateEmailId(), "male","active");
				
				//create a user : POST api
				Response res=given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.body(user)                  //serialization
				.when()
				.post("/public/v2/users");
				
				res.prettyPrint();
				
				int id=res.path("id");
				
				System.out.println("user id is : "+id);
				
				
				//fetch  user details : using deserialization
				Response getres=given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.when()
				.get("/public/v2/users/"+id);
				
				ObjectMapper obj=new ObjectMapper();
				
				try 
				{
					UserPOJO userResponse=obj.readValue(getres.asString(),UserPOJO.class);
					
					System.out.println(userResponse.getId());
					System.out.println(userResponse.getName());
					System.out.println(userResponse.getEmail());
					
					
					//assertions :checking validations request data and response data
					Assert.assertEquals(user.getEmail(), userResponse.getEmail());
					Assert.assertEquals(user.getName(), userResponse.getName());
					
				} catch (JsonMappingException e) 
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (JsonProcessingException e) 
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
		 		
			}
			
			
			// using builder pattern : how to create object of pojo class 
			// for this : we given anotaion in pojo class like @Builder .this annotation coming from Lombok 
			@Test
			public void CreateUSer_API_chainingConcept_builderpattern()
			{
				//this is normal way to create object of pojo class
				//UserPOJO user=new UserPOJO("Ram",generateEmailId(), "male","active");
				
				
				//using builder class to create object of POJO class
				UserPOJO user=new UserPOJO().builder()
											.name("Shyam")
											.email(generateEmailId())
											.gender("male")
											.status("active")
											.build();
				
				
				
				
				//create a user : POST api
				Response res=given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.body(user)                  //serialization
				.when()
				.post("/public/v2/users");
				
				res.prettyPrint();
				
				int id=res.path("id");
				
				System.out.println("user id is : "+id);
				
				
				//fetch  user details : using deserialization
				Response getres=given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.when()
				.get("/public/v2/users/"+id);
				
				ObjectMapper obj=new ObjectMapper();
				
				try 
				{
					UserPOJO userResponse=obj.readValue(getres.asString(),UserPOJO.class);
					
					System.out.println(userResponse.getId());
					System.out.println(userResponse.getName());
					System.out.println(userResponse.getEmail());
					
					
					//assertions :checking validations request data and response data
					Assert.assertEquals(user.getEmail(), userResponse.getEmail());
					Assert.assertEquals(user.getName(), userResponse.getName());
					
				} catch (JsonMappingException e) 
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (JsonProcessingException e) 
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
		 		
			}


	
}
