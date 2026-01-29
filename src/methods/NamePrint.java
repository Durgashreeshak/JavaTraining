package methods;
import java.util.Scanner;

public class NamePrint {
	public static String namePrint(String name) {
		return "I will marry you " + name;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a name:");
		String name=sc.nextLine();
		String marry=(namePrint(name));
		System.out.println(marry);

	}

}
