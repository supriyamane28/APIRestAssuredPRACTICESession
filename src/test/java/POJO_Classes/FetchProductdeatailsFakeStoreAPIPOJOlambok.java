package POJO_Classes;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FetchProductdeatailsFakeStoreAPIPOJOlambok 
{

	private int id;
	private String title;
	private float price;
	private String description;
	private String category;
	private String image;
	private Rating rating;
	
	//inner public class Rating
	@Data
	@NoArgsConstructor
	@AllArgsConstructor

	public static class Rating
	{
		private float rate;
		private int count;		
			
	}//end of inner class
	
}
