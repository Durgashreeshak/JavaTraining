package methods;

import java.util.Scanner;

public class CheckNumberIsEvenOrOddIfOddCheckForPrime {

		    static boolean isEven(int num) {
		        if (num % 2 == 0)
		            return true;
		        else
		            return false;
		    }

		    static boolean isPrime(int num) {
		        if (num <= 1)
		            return false;

		        for (int i = 2; i <= num / 2; i++) {
		            if (num % i == 0)
		                return false;
		        }
		        return true;
		    }

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter a number: ");
		        int n = sc.nextInt();

		        if (isEven(n)) {
		            System.out.println(n + " is an Even number");
		        } else {
		            System.out.println(n + " is an Odd number");

		            if (isPrime(n)) {
		                System.out.println(n + " is a Prime number");
		            } else {
		                System.out.println(n + " is not a Prime number");
		            }
		        }
		    }
		}


	


