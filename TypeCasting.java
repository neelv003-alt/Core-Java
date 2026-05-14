
public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
byte b = 10;
short s = b;
int i = s;
float f = i;
double d = f;
System.out.println("widening castion(automatic):" +f   +i   +s);
//type casting from high to low
double dd = 99.77;
int id =(int)dd;
System.out.println("typecasting value : " +id);
System.out.println("double value : "+dd );

byte bt = (byte)dd;
char cr =(char)dd;
System.out.println("byte and Char" +bt +cr);
	}

}
