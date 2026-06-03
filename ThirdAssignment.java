// Call static method inside the main method

package module1;

public class ThirdAssignment // Class
{
    static void add() 
    {
    	System.out.println("Addition");
    }
    static void sub()
    {
    	 
      System.out.println("Substraction");
    
    }
    static void mul()
    {
    	System.out.println("Multiplication");
    	
    }
    static void div()
    {
    	System.out.println("Division");
    	
    }
    static void mod()
    {
    	System.out.println("Modulus");
    }
    
    public static void main(String[] args) // Main Method
    {
		System.out.println("Main Method");
		add();
		sub();
		div();
		mod();
	}
}


