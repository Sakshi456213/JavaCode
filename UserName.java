package module1;

public class UserName
{
 public static void main(String[] args) 
 {
	 String username = "admin";
     String password = "1234";
     String role = "Admin";

     if (username.equals("admin"))
     {
         if (password.equals("1234")) 
         {

             if (role.equals("Admin"))
             {
                 System.out.println("Full Access");
             } 
             else if (role.equals("User"))
             {
                 System.out.println("Limited Access");
             }
             else 
             {
                 System.out.println("Guest Access");
             }

         }
         else
         {
             System.out.println("Wrong Password");
         }
     }
     else
     {
         System.out.println("Invalid Username");
     }
 }
}

