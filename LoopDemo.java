package DemoProgramme;

public class LoopDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// loop- Scenarios :
		/* if - Syntax
		  if (condition) {
			  // block of code to be executed if the condition is true
		} */
		
		boolean b = true;
		
		if(b)
		{
			System.out.println("b is trure statement exected");
		}
		
		int a = 20;
		int c = 30;
		if(c>a) //> or < or >= or <= or == //nested if statement
		{
			System.out.println("c is greater then a");
		}
		
		/* else - Syntax
		  if (condition) {
			  // block of code to be executed if the condition is true
		} else {
		  // block of code to be executed if the condition is false
		}*/
		
		System.out.println("if-else statement");
		int x = 20;
		int y = 40;
		if (x>y) //false --> > or < or >= or <= or ==
		{
			System.out.println("if condition executed");
			
		}
		else
		{
			System.out.println("False statement executed");
		}
		/* else - if condition 
		 if (condition1) {
               // block of code to be executed if condition1 is true
            } else if (condition2) {
               // block of code to be executed if condition1 is false and condition2 is true
            } else {
              // block of code to be executed if both conditions are false
            }
		 */
		System.out.println("else if -- statement");
		if (x>y) //false --> > or < or >= or <= or ==
		{
			System.out.println("if condition executed");
			
		}
		else if(x>=21)
		{
			System.out.println("else if statement executed");
		}
		else
		{
			System.out.println("else  statement executed");
		}
		System.out.println("Switch statement");

/*int day = 5;
switch (day) {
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
    {
    	System.out.println("date exceeded in the week");
    }*/
}

	}


