package serialization_deserialization_POJO_Lombok;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO_Classes.ComplexJsonPOJO;
import POJO_Classes.ComplexJsonPOJO.Category;
import POJO_Classes.ComplexJsonPOJO.Tag;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ComplexJsonPOJOLombok 
{

	@Test
	public void petstoreApiLombok()
	{
		RestAssured.baseURI="https://petstore.swagger.io";
		
		
		//create a object of category inner class .becoz we need to pass data in main POJO class object
		Category c=new Category(23, "Animal");   
		
		//creting the list for photourl
		List<String> photoList=new ArrayList<String>();
		photoList.add("https://www.dog.com");
		photoList.add("https://www.dog1.com");
		
		
		//code for tag as class and list also
			//2 object created for class tag
			Tag t1=new Tag(1,"pop");
			Tag t2=new Tag(2,"push");
		//now creating the list of tag class
			List<Tag> taglist=new ArrayList<Tag>();
			taglist.add(t1);
			taglist.add(t2);
		
		
		//created POJO class object
		ComplexJsonPOJO pe=new ComplexJsonPOJO(111, c, "Tommy", photoList, taglist, "available");
		
		
		// create request serialization
		Response res=given().log().all()
		.contentType(ContentType.JSON)
		.body(pe)                  //serialization
		.when()
		.post("/v2/pet");
		
		res.prettyPrint();
		
		
		// fetch the responase using deserialization
		
		ObjectMapper obj=new ObjectMapper();
		try
		{
			ComplexJsonPOJO petresponse=obj.readValue(res.asString(), ComplexJsonPOJO.class);
			
			System.out.println(petresponse.getId());
			System.out.println(petresponse.getName());
			System.out.println(petresponse.getStatus());
			
			System.out.println(petresponse.getCategory().getId());
			System.out.println(petresponse.getCategory().getName());
			
			System.out.println(petresponse.getPhotoUrls());
			
			System.out.println(petresponse.getTags().get(0).getId());
			System.out.println(petresponse.getTags().get(0).getName());
			System.out.println(petresponse.getTags().get(1).getId());
			System.out.println(petresponse.getTags().get(1).getName());
			
			
			
		} 
		catch (JsonMappingException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	
	//Builder pattern 
	@Test
	public void petstoreApiLombok_builder()
	{
		RestAssured.baseURI="https://petstore.swagger.io";
		
		
		//create a object of category inner class .becoz we need to pass data in main POJO class object
		Category c=new Category(23, "Animal");   
		
		//creting the list for photourl
		List<String> photoList=new ArrayList<String>();
		photoList.add("https://www.dog.com");
		photoList.add("https://www.dog1.com");
		
		
		//code for tag as class and list also
			//2 object created for class tag
			Tag t1=new Tag(1,"pop");
			Tag t2=new Tag(2,"push");
		//now creating the list of tag class
			List<Tag> taglist=new ArrayList<Tag>();
			taglist.add(t1);
			taglist.add(t2);
		
		
			/**
			 * //created POJO class object
		ComplexJsonPOJO pe=new ComplexJsonPOJO(111, c, "Tommy", photoList, taglist, "available");
		
			 */
		
			// creating object of POJO class using builder pattern
			ComplexJsonPOJO pe=new ComplexJsonPOJO().builder()
					.name("Tommy")
					.id(111)
					.category(c)
					.photoUrls(photoList)
					.tags(taglist)
					.status("available")
					.build();
					
					
		
		// create request serialization
		Response res=given().log().all()
		.contentType(ContentType.JSON)
		.body(pe)                  //serialization
		.when()
		.post("/v2/pet");
		
		res.prettyPrint();
		
		
		// fetch the responase using deserialization
		
		ObjectMapper obj=new ObjectMapper();
		try
		{
			ComplexJsonPOJO petresponse=obj.readValue(res.asString(), ComplexJsonPOJO.class);
			
			System.out.println(petresponse.getId());
			System.out.println(petresponse.getName());
			System.out.println(petresponse.getStatus());
			
			System.out.println(petresponse.getCategory().getId());
			System.out.println(petresponse.getCategory().getName());
			
			System.out.println(petresponse.getPhotoUrls());
			
			System.out.println(petresponse.getTags().get(0).getId());
			System.out.println(petresponse.getTags().get(0).getName());
			System.out.println(petresponse.getTags().get(1).getId());
			System.out.println(petresponse.getTags().get(1).getName());
			
			
			
		} 
		catch (JsonMappingException e) 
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
