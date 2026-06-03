// WAJP to validate a user login system using nested if-else statements.
// If the username  is incorrect then check the password if password is correct 14 assignmen

package module1;

public class NestedIfElseBlock

{
public static void main(String[] args) 
{
    String correctUsername = "admin";
    String correctPassword = "1234";

    // User input (manually given)
    String username = "admin";
    String password = "1234";

    if (username.equals(correctUsername)) 
    {
        if (password.equals(correctPassword)) 
        {
            System.out.println("Login Successful");
        } 
        else 
        {
            System.out.println("Incorrect Password");
        }
    } 
    else 
    {
        System.out.println("Invalid Username");
    }
}
}
