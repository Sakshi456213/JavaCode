package module1;

public class MethodOverloading20 
{
	static void login(String email) 
	{
        if (email.endsWith("@gmail.com"))
        {
            System.out.println("Valid Email");
        } 
        else 
        {
            System.out.println("Invalid Email");
        }
    }

    static void login(String email, String password) 
    {
        if (email.endsWith("@gmail.com") && password.length() > 6) 
        {
            System.out.println("Email & Password Valid");
        }
        else 
        {
            System.out.println("Invalid Email or Password");
        }
    }

    static void login(String email, String password, String otp)
    {
        if (email.endsWith("@gmail.com") && password.length() > 6 && otp.length() > 4) 
        {
            System.out.println("Login Successful");
        } 
        else
        {
            System.out.println("Invalid Login Details");
        }
    }

    public static void main(String[] args) {
        login("abc@gmail.com");
        login("abc@gmail.com", "1234567");
        login("abc@gmail.com", "1234567", "98765");
    }
}

