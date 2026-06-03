// Take age as input If age>18 check if age>60 else print not eligible to vote

package module1;

public class IfElseBlock4 
{
	public static void main(String[] args) 
	{ 
		int age = 25;
		 if(age > 18)
	        {
	            System.out.println("Eligible to vote");

	            if(age > 60)
	            {
	                System.out.println("Senior Citizen");
	            }
	        }
	        else
	        {
	            System.out.println("Not eligible to vote");
	        }
	    }
	}
