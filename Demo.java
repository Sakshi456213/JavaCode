package module1;

public class Demo 
{

    // Constructor overloading
    Demo() {
        System.out.println("Default Constructor");
    }

    Demo(int a) {
        System.out.println("Constructor with 1 parameter: " + a);
    }

    // Method overloading
    void add(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Sum: " + (a + b + c));
    }

    public static void main(String[] args) {
        Demo d1 = new Demo();
        Demo d2 = new Demo(10);

        d1.add(5, 10);
        d1.add(1, 2, 3);
    }
}
	
	

