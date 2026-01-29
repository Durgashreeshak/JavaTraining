package methods;
import java.util.Scanner;
public class PositiveNegative {
public static String pn(int num) {
	if(num>0)
	{
		return "Positive";	
	}else {
		
		return "Negative";
	}
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
			//pn(-2);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		String y=pn(sc.nextInt());
		System.out.println(y);
	}
}
