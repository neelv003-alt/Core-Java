package DemoProgramme;

public class DataTypesVeriables {
	static int myNum ; 
	int b ;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DataTypesVeriables db = new DataTypesVeriables();
		//int myNum = 5;               // Integer (whole number)
		float myFloatNum = 5.99f;    // Floating point number
		char myLetter = 'D';         // Character
		boolean myBool = true;       // Boolean
		String myText = "Hello";     // String
		try {
			System.out.println("Integer number :" +myNum);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Instance vaiable :" +db.b);
		
		System.out.println("Floating point number " +myFloatNum);
		System.out.println("Character :"+myLetter );
		System.out.println("Boolean :" +myBool);
		System.out.println("String : " +myText);

	}

}
