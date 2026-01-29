package decision_statements;

public class ElseIfLadder {

	public static void main(String[] args) {
		int budget = 700;
		int pizza = 1500;
		int coffee = 1200;
		int burger = 800;
		
		if(budget >= pizza) {
			System.out.println("Dont Buy!");
		}else if(budget >= coffee) {
			System.out.println("Seems Expensive..@");
		}else {
			System.out.println("Lets Buy the Burger!");
		}
		 ////////////////////
		 
		
		int marks = 80;
		
		if(marks >= 90) {
			System.out.println("Excellent!");
		}
		else if(marks >= 80) {
			System.out.println("Very Good!");
		}
		else if(marks >= 70) {
			System.out.println("Not Bad.Satisfactory");
		}
		else {
			System.out.println("Perform Well in the next exam!");
		}
	}
}

