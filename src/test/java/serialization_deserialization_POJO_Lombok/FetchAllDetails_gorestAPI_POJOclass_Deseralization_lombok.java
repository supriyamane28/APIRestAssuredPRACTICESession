package serialization_deserialization_POJO_Lombok;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO_Classes.FetchallUserGoRestGETMethodPOJOLombok;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;

public class FetchAllDetails_gorestAPI_POJOclass_Deseralization_lombok 
{
	
	@Test
	public void getallUserDetailsAPITest_with_POJO()
	{
		RestAssured.baseURI="https://gorest.co.in";
		
		Response res=given().log().all()
		.when()
		.get("/public/v2/users/");
		
		ObjectMapper obj=new ObjectMapper();
		try {
			
			FetchallUserGoRestGETMethodPOJOLombok alldetails[]=obj.readValue(res.asString(), FetchallUserGoRestGETMethodPOJOLombok[].class);
			
			for(FetchallUserGoRestGETMethodPOJOLombok e:alldetails)
			{
				System.out.println("ID's are : "+e.getId());
				System.out.println("name are : "+e.getName());
				System.out.println("email's are : "+e.getEmail());
				System.out.println("Gender's are : "+e.getGender());
				System.out.println("Statuses are : "+e.getStatus());
				
			}
			
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
