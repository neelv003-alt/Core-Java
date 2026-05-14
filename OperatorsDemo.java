package DemoProgramme;

public class OperatorsDemo {
	int a=1;
	int b =40; //instance variables
   final static int X = 5;


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OperatorsDemo  od = new OperatorsDemo ();
		
		int sum1 = 100 + 50;        // 150 (100 + 50)
		int sum2 = sum1 + 250;      // 400 (150 + 250)
		int sum3 = sum2 + sum2;     // 800 (400 + 400)
		int sum4 =X+250;
	
		try {
			System.out.println("B valye  : " +od.b); //Instance variable
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int d = od.a+od.b;
		System.out.println("d value : " +d);
		System.out.println("sum1 : " +sum1);
		System.out.println("sum2 : " +sum2);
		System.out.println("Sum3 :" +sum3);
		System.out.println("---------arthematic operation------------------------");
		
		//arthematic operation
		int x = 10;
		double y = 3.000d;

		System.out.println(x + y); // 13
		System.out.println(x - y); // 7
		System.out.println(x * y); // 30
		System.out.println(x / y); // 3
		System.out.println(x % y); // 1
		
		//pre-increment 
		

		//++X; // Increment x by 1
		//X=X+1;
		System.out.println("Pre-Increment");
		System.out.println(sum4);
		//X++;
		System.out.println("Post-Increment");
		System.out.println(sum4);
		
		//Decrement operator
		
		int Y = 5;
		System.out.println(Y);
		System.out.println("Pre-Increment");

		--Y; // Decrement x by 1
		System.out.println(Y);
//assignment operator 
		int w = 10;
		System.out.println("assignment operator +/-");
		//w+=5;
		w -= 5;
		System.out.println(w);
		
		//comparision 
		int a = 5;
		int b = 3;
		System.out.println("comparasion operator </>/<=/>=/==/!=");
		System.out.println(a > b);
	}

}
