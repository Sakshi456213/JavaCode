package module1;

public class SmartCalculator
{
	        // numbers addition
		    static int calculate(int a, int b) {
		        return a + b;
		    }

		    //  numbers addition
		    static int calculate(int a, int b, int c) {
		        return a + b + c;
		    }

		    // multiplication
		    static double calculate(double a, double b) {
		        return a * b;
		    }

		    // subtraction
		    static double calculate(int a, double b) {
		        return a - b;
		    }

		    public static void main(String[] args) {
		        System.out.println(calculate(5, 3));
		        System.out.println(calculate(5, 3, 2));
		        System.out.println(calculate(2.5, 3.5));
		        System.out.println(calculate(10, 4.5));
		    }
		}

