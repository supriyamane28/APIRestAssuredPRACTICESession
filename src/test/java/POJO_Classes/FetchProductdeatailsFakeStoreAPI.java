package POJO_Classes;

public class FetchProductdeatailsFakeStoreAPI 
{

	private int id;
	private String title;
	private float price;
	private String description;
	private String category;
	private String image;
	
	//here rating is creating as class .becoz in that we have 2 variables like rate and count
	// below we create inner class Rating
	private Rating rating;             
	
	FetchProductdeatailsFakeStoreAPI()
	{
		
	}

	public FetchProductdeatailsFakeStoreAPI(int id, String title, float price, String description, String category,
			String image, Rating rating) {
		
		this.id = id;
		this.title = title;
		this.price = price;
		this.description = description;
		this.category = category;
		this.image = image;
		this.rating = rating;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public Rating getRating() {
		return rating;
	}

	public void setRating(Rating rating) {
		this.rating = rating;
	}
	
	
	
	
	
	//inner public class Rating
	public static class Rating
	{
		private float rate;
		private int count;
		
		public Rating()
		{
		
		}

		public Rating(float rate, int count) {
			
			this.rate = rate;
			this.count = count;
		}

		public float getRate() {
			return rate;
		}

		public void setRate(float rate) {
			this.rate = rate;
		}

		public int getCount() {
			return count;
		}

		public void setCount(int count) {
			this.count = count;
		}
		
				
	
	}//end of inner class
	
}
