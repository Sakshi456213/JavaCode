package module1;

import java.util.Scanner;

public class AssignmentNo24 
{
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter age: ");
	        int age = sc.nextInt();

	        System.out.print("Enter marks of 3 subjects: ");
	        int s1 = sc.nextInt();
	        int s2 = sc.nextInt();
	        int s3 = sc.nextInt();

	        int total = s1 + s2 + s3;
	        double avg = total / 3.0;

	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Total: " + total);
	        System.out.println("Average: " + avg);
	    }
	}


