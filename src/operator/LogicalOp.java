package operator;

public class LogicalOp {

	public static void main(String[] args) {
		int x=10,y=5;
		boolean result=(x>y && x!=0);
		System.out.println("Result:"+ result);
		
		int a=5,b=3;
		boolean result1=(a>10&&b>5)||(a==5&&b<4);
		System.out.println(result1);
		
		x=20;
		System.out.println(x<10||x>15);
		
		boolean flag=true;
		System.out.println(!flag);
		
		
		
		
		
		
		
		
		
	}

}
