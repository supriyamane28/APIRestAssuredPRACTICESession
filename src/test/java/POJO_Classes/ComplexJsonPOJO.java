package POJO_Classes;

import java.util.List;

import javax.swing.text.html.HTML.Tag;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplexJsonPOJO 
{
	/**
	 * JSON :
	 * {
    "id": 101,
    "category": {
        "id": 1,
        "name": "Animal"
    },
    "name": "Tommy",
    "photoUrls": [
        "https://www.dog.com",
        "https://www.dog1.com"
    ],
    "tags": [
        {
            "id": 1,
            "name": "pop"
        },
        {
            "id": 2,
            "name": "push"
        }
    ],
    "status": "available"
}
	 */

	
	private Integer id;
	private Category category;
	private String name;
	private List<String> photoUrls;
	private List<Tag> tags;
	private String status;
	
	//inner class Category
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class Category
	{
		private Integer id;
		private String name;
		
	}
	
	
	//inner class Tag
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class Tag
	{
		private Integer id;
		private String name;
	}
	
	
}
