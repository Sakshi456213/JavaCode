// IF marks > 35 print "pass" if marks > 75 "distinction" else if marks 60 " first class" else "second class" else "fail"


package module1;

public class Result 
{
	public static void main(String[] args) 
	{
		int marks = 65; 

        if (marks > 75) 
        {
            System.out.println("Distinction");
        } 
        else if (marks > 60) 
        {
            System.out.println("First Class");
        } 
        else if (marks > 35) 
        {
            System.out.println("Second Class");
        } 
        else 
        {
            System.out.println("Fail");
        }
    }
}
		
