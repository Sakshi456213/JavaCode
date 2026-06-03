// WAP to check if a number is positive, negative, or zero.if positive check if it is even or odd. if negative check if its is a even or odd

package module1;

public class NumCheck
{
	public static void main(String[] args) 
	{
		int  num = -7;
		
		if (num > 0)
            System.out.println("Positive");
        else if (num < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");

        if (num != 0)
        {
            if (num % 2 == 0)
                System.out.println("Even");
            else
                System.out.println("Odd");
        }
    }
}

