package decision_statements;
import java.util.Scanner;
public class Switch {

	public static void main(String[] args) {
		int a=1;
	
		Scanner sc =new Scanner(System.in);
		
		System.out.println("1 Withdraw");
		System.out.println("2 Deposite");
		System.out.println("3 Check Balance");
		System.out.println("4 Exit");
		System.out.println("Enter the choice");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:{
			System.out.println("Withdraw the amount");
			break;
		}
		
		
		case 2:{
			System.out.println("Deposite the amount");
			break;
		}

		case 2+1:{
			System.out.println("Check balance");
			break;
		}

		case 2+2:{
			System.out.println("Exit");
			break;
		}
		default:{
			System.out.println("Wrong choice");
		}
	}

}
}