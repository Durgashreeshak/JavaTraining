package methods;
public class ReturnType {
			public static int loveLetter() {  //void or int or byte or String
				System.out.println("I Love You");
				System.out.println("Yours lovely boy DSK...");
				return 500;// return 50; or return "I Love you too";
			}
			public static void main(String[] args) {
				System.out.println("Pooja");
				int Rs=loveLetter();// byte or String 
				System.out.println(Rs);
			}
		}