package serialization_deserialization_pojoClass;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO_Classes.FetchProductdeatailsFakeStoreAPI;
import POJO_Classes.FetchProductdeatailsFakeStoreAPIPOJOlambok;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class FetchAllProductDetails_fakestoreapi_POJOclass_Deseralization 
{
	
	@Test
	public void getallProductAPITest_with_POJO()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res=given().log().all()
		.when()
		.get("/products");
		
		ObjectMapper ob=new ObjectMapper();
		try {
			FetchProductdeatailsFakeStoreAPI product[]=ob.readValue(res.asString(), FetchProductdeatailsFakeStoreAPI[].class);   //deserialzation
			
			for(FetchProductdeatailsFakeStoreAPI e: product)
			{
				System.out.println("Id's are : "+e.getId());
				
				System.out.println("Titles are : "+e.getTitle());
				
				System.out.println("description's are : "+e.getDescription());
				
				System.out.println("categories's are : "+e.getCategory());
				
				System.out.println("Images's are : "+e.getImage());
				
				System.out.println("Rating rate's are : "+e.getRating().getRate());
				
				System.out.println("Rating count's are : "+e.getRating().getCount());
				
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
