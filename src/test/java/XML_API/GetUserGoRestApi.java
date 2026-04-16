package XML_API;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
public class GetUserGoRestApi 
{
	@Test
	public void getAllUser()
	{
		RestAssured.baseURI="https://gorest.co.in";
		
		Response res=given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.when()
		.get("/public/v2/users.xml");
		
		res.prettyPrint();
		
		XmlPath xmlobj=new XmlPath(res.body().asString());
		
		//fetch all id's
		List<Integer> listID=xmlobj.getList("objects.object.id");
		System.out.println("size of ID :"+listID.size());
		
		System.out.println("ID's are  :"+listID);
		
		//fetch all email's
				List<String> listemail=xmlobj.getList("objects.object.email");
				System.out.println("size of email :"+listemail.size());
				
				System.out.println("email's are  :"+listemail);
				
		
		
	}

}
