package module1;

public class ValidateScore21 
{
	static void validateScore(int score)
	{
	        if (score >= 0 && score <= 100) 
	        {
	            System.out.println("Valid Score");
	        } 
	        else 
	        {
	            System.out.println("Invalid Score");
	        }
	    }

	    static void validateScore(int score, int passingScore)
	    {
	        if (score >= passingScore) 
	        {
	            System.out.println("Passed");
	        } 
	        else 
	        {
	            System.out.println("Failed");
	        }
	    }

	    static void validateScore(int score, int passingScore, boolean isBonus) 
	    {
	        if (score >= passingScore && isBonus)
	        {
	            System.out.println("Excellent");
	        }
	        else
	        {
	            System.out.println("Not Excellent");
	        }
	    }

	    public static void main(String[] args) {
	        validateScore(85);
	        validateScore(85, 40);
	        validateScore(85, 40, true);
	    }
	}


