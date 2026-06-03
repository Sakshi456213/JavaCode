// WAP USING SWITCH CASE TO DISPLAYDAYS OF THE WEEK : 1 FOR MONDAY, 2 FOR TUESDAY ETC 7 FOR SUNDAY. IF THE INPUT IS NOT IN BETWEEN 1-7, PRINT "INVALID DAY"

package module1;

public class SwitchCase
{
   public static void main(String[] args) 
   
	       {
	           int day = 3;   

	           switch(day)
	           {
	               case 1:
	                   System.out.println("Monday");
	                   break;

	               case 2:
	                   System.out.println("Tuesday");
	                   break;

	               case 3:
	                   System.out.println("Wednesday");
	                   break;

	               case 4:
	                   System.out.println("Thursday");
	                   break;

	               case 5:
	                   System.out.println("Friday");
	                   break;

	               case 6:
	                   System.out.println("Saturday");
	                   break;

	               case 7:
	                   System.out.println("Sunday");
	                   break;

	               default:
	                   System.out.println("Invalid Day");
	           }
	       }
	   }
   
