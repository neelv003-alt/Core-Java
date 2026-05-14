
public class PrintNumbers {
 static byte a;
 int b;
 int c=10;
 float f = 10.7f;
 final String s ="Venkat";
 String s2 = s;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int g=30;
		PrintNumbers pn = new PrintNumbers();
		
		try {
			System.out.println("Print a : " +a);
			System.out.println("Print b value :" +pn.b);
			System.out.println("PRINT C VALUE :" +pn.c);
			System.out.println("Float value : "+pn.f);
			System.out.println("adding two numbers : " +a+pn.b);
			System.out.println("multiplication :" +pn.c*pn.f);
			System.out.println("Print the final keyword :" +pn.s);
			System.out.println(g);
		
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
