package BodyData_variousWay;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class DifferentWayToPassBodyData 
{

	
	//body data passed via text
	@Test
	public void bodyData_TEXT()
	{
		RestAssured.baseURI="https://httpbin.org/";
		
		String text="My Name is Supriya";
		 
		Response res=given().log().all()
		.contentType(ContentType.TEXT)
		.body(text)
		.when()
		.post("/post");
		
		res.prettyPrint();		
		
	}
	
	
	//body data passed via javascript
	/**
				function sum() {
			    x = 10;
			    y = 20;
			
			    console.log(x + y);
			}
	 */
		@Test
		public void bodyData_javascript()
		{
			RestAssured.baseURI="https://httpbin.org/";
			
			String javascripttext="function sum() {\r\n"
					+ "    x = 10;\r\n"
					+ "    y = 20;\r\n"
					+ "\r\n"
					+ "    console.log(x + y);\r\n"
					+ "}";
			 
			Response res=given().log().all()
			.header("Content-Type","application/javascript")
			.body(javascripttext)
			.when()
			.post("/post");
			
			res.prettyPrint();		
			
		}
		
		
		//body data passed via html
		/**
				<html>
				<body>
				
				    <h1>Welcome to My Simple Page</h1>
				    <p>My First Paragraph</p>
				
				</body>
				</html>
		 */
				@Test
				public void bodyData_html()
				{
					RestAssured.baseURI="https://httpbin.org/";
					
					String htmltext="<html>\r\n"
							+ "<body>\r\n"
							+ "\r\n"
							+ "    <h1>Welcome to My Simple Page</h1>\r\n"
							+ "    <p>My First Paragraph</p>\r\n"
							+ "\r\n"
							+ "</body>\r\n"
							+ "</html>";
					 
					Response res=given().log().all()
							.contentType(ContentType.HTML)
					.body(htmltext)
					.when()
					.post("/post");
					
					res.prettyPrint();		
					
				}
				


				//body data passed via xml
				/**
						<?xml version="1.0" encoding="UTF-8"?>
						<bookstore>
						    <book category="fiction">
						        <title lang="en">The Lord of the Rings</title>
						        <author>J.R.R. Tolkien</author>
						        <year>1954</year>
						        <price>22.99</price>
						    </book>
						    <book category="programming">
						        <title lang="en">Clean Code</title>
						        <author>Robert C. Martin</author>
						        <year>2008</year>
						        <price>45.00</price>
						    </book>
						</bookstore>	
				 */
						@Test
						public void bodyData_xml()
						{
							RestAssured.baseURI="https://httpbin.org/";
							
							String xmltext="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
									+ "<bookstore>\r\n"
									+ "    <book category=\"fiction\">\r\n"
									+ "        <title lang=\"en\">The Lord of the Rings</title>\r\n"
									+ "        <author>J.R.R. Tolkien</author>\r\n"
									+ "        <year>1954</year>\r\n"
									+ "        <price>22.99</price>\r\n"
									+ "    </book>\r\n"
									+ "    <book category=\"programming\">\r\n"
									+ "        <title lang=\"en\">Clean Code</title>\r\n"
									+ "        <author>Robert C. Martin</author>\r\n"
									+ "        <year>2008</year>\r\n"
									+ "        <price>45.00</price>\r\n"
									+ "    </book>\r\n"
									+ "</bookstore>";
							 
							Response res=given().log().all()
									.contentType(ContentType.XML)
							.body(xmltext)
							.when()
							.post("/post");
							
							res.prettyPrint();		
							
						}
						


						//body data passed via file/multipart form 
								@Test
								public void bodyData_file()
								{
									RestAssured.baseURI="https://httpbin.org/";
									
									File fp=new File("src/test/resources/data/AddUser_gorest_API_POST_method.json")	;
									
									Response res=given().log().all()
											.contentType(ContentType.MULTIPART)
									.multiPart(fp)
									.multiPart("name","Supriya")
									.when()
									.post("/post");
									
									res.prettyPrint();		
									
								}
								

								//body data passed binary 
										@Test
										public void bodyData_binary()
										{
											RestAssured.baseURI="https://httpbin.org/";
											
											File fp=new File("src/test/resources/data/AddUser_gorest_API_POST_method.json")	;
											
											Response res=given().log().all()
													.contentType(ContentType.BINARY)
											.body(fp)
											.when()
											.post("/post");
											
											res.prettyPrint();		
											
										}
										

						
				
}
