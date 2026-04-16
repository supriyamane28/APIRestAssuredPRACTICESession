package POJO_Classes;

public class CreateAuthTokenRestfulBookerCreditialBodyData
{
	/**
	 *API details :CreateAuth_token_RestfulBooker_API 
	 POSTMAN BODY :
	 {
    "username" : "admin",
    "password" : "password123"
	}
	
	here you use same filds name while creating variables in pojo class like username and password.Dont change varibale names
	 */
	
	// private data
	private String username;
	private String password;
		
	//parameterized constructor
	public CreateAuthTokenRestfulBookerCreditialBodyData(String username, String password)
	{
		
		this.username = username;
		this.password = password;
	}
	
	// public methods or getter() and setter()

	public String getUsername()
	{
		return username;
	}

	public void setUsername(String username) 
	{
		this.username = username;
	}

	public String getPassword()
	{
		return password;
	}

	public void setPassword(String password) 
	{
		this.password = password;
	}
	
	
	


}
