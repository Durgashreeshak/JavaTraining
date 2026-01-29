package scanner;
import java.util.Scanner;
public class Demo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the String data");
		String stringData=sc.nextLine();
		System.out.println(stringData);
		
		// Here next means only a single word is printed
		// nextLine means it prints a whole sentence or line
		
		System.out.println("Enter the boolean data");
		boolean booleanData=sc.nextBoolean();
		System.out.println(booleanData);
		
		System.out.println("Enter the byte data");
		byte byteData=sc.nextByte();
		System.out.println(byteData);
		
		System.out.println("Enter the short data");
		short shortData=sc.nextShort();
		System.out.println(shortData);
		
		System.out.println("Enter the integer data");
		int intData=sc.nextInt();
		System.out.println(intData);
		
		System.out.println("Enter the long data");
		long longData=sc.nextLong();
		System.out.println(longData);

		System.out.println("Enter the float data");
		float floatData=sc.nextFloat();
		System.out.println(floatData);
		
		System.out.println("Enter the double data");
		double doubleData=sc.nextDouble();
		System.out.println(doubleData);
		
		System.out.println("Enter the char data");
		char charData=sc.next().charAt(0);
		System.out.println(charData);
		

	}

}
