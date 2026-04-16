package serialization_deserialization_POJO_Lombok;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO_Classes.FetchProductdeatailsFakeStoreAPIPOJOlambok;
import io.restassured.RestAssured;
import io.restassured.response.Response;


public class FetchAllProductDetails_fakestoreapi_POJOclass_Deseralization_lombok 
{
	
	@Test
	public void getallProductAPITest_with_POJO_lombok()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res=given().log().all()
		.when()
		.get("/products");
		
		ObjectMapper ob=new ObjectMapper();
		try {
			FetchProductdeatailsFakeStoreAPIPOJOlambok product[]=ob.readValue(res.asString(), FetchProductdeatailsFakeStoreAPIPOJOlambok[].class);   //deserialzation
			
			for(FetchProductdeatailsFakeStoreAPIPOJOlambok e: product)
			{
				System.out.println("Id's are : "+e.getId());
				
				System.out.println("Titles are : "+e.getTitle());
				
				System.out.println("description's are : "+e.getDescription());
				
				System.out.println("categories's are : "+e.getCategory());
				
				System.out.println("Images's are : "+e.getImage());
				
				// ✅ Safe null check (good practice)
                if (e.getRating() != null) 
                {
                    System.out.println("Rate: " + e.getRating().getRate());
                    System.out.println("Count: " + e.getRating().getCount());
                }
			}
			
			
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
