package module1;

public class AssignmentNo22 
{
	
	    public static void main(String[] args) {
	        int marks = 76;

	        switch (marks / 10) {
	            case 10:
	            case 9:
	            case 8:
	            case 7:
	                System.out.println("Distinction pass");
	                break;
	            case 6:
	                System.out.println("First Class pass");
	                break;
	            case 5:
	            case 4:
	                System.out.println("Second Class pass");
	                break;
	            default:
	                System.out.println("Fail");
	        }
	    }
	}


