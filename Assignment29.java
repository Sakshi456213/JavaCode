package module1;

public class Assignment29
{
	
	    public static void main(String[] args) {

	        // 1 to n
	        for (int i = 1; i <= 5; i++)
	            System.out.println(i);

	        // Even numbers
	        for (int i = 0; i <= 10; i++)
	            if (i % 2 == 0)
	                System.out.println(i);

	        // Odd numbers
	        for (int i = 1; i <= 10; i++)
	            if (i % 2 != 0)
	                System.out.println(i);

	        // Sum of n numbers
	        int sum = 0;
	        for (int i = 1; i <= 5; i++)
	            sum += i;
	        System.out.println("Sum: " + sum);

	        // Multiplication table
	        int n = 5;
	        for (int i = 1; i <= 10; i++)
	            System.out.println(n + " x " + i + " = " + (n * i));
	    }
	}


