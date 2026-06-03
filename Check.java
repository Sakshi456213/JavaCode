// WAP to find the largest of two numbers and check if it is even or odd

package module1;

public class Check 
{
	public static void main(String[] args)
	{
		int a=20;
		int b=15;
		int largest;
		
		// Step 1: Find Largest
		if(a>b)
		{
			largest = a;
	
		}
		else 
		{
			largest = b;
		}
		 System.out.println("Largest number is : " + largest);
		
		// Step 2: Check even or odd
	        if(largest % 2 == 0)
	        {
	            System.out.println("It is Even");
	        }
	        else
	        {
	            System.out.println("It is Odd");
	        }
	    }
}

