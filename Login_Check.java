package Practice;

public class Login_Check {

	public static void main(String[] args) {
		String username="Admin";
		String password="ac123";
		if (username=="Admin" && password=="abc123")
		{
			System.out.println("Login Succesfull");
		}
		else
		{
			System.out.println("Login Failed, Try Again");
		}
	}

}
