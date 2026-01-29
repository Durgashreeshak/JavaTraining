package operator;

public class TernaryOp {

	public static void main(String[] args) {
		int a=10,b=10;
		String result=a==b?"True":"False";
		System.out.println(result);
		
		int u=5,v=10;
		String result1=u<v?u+" is small":v+" is max";
		System.out.println(result1);
		
		int x=10,y=20;
		System.out.println(x==y?"Hi":"Bye");
		
		String s="Hi",t="Hi";
		System.out.println(s==t?"hi":"bye");
		
		a=17;
		b=19;
		String res=a<b?"hi":"bye";
		System.out.println(res);

	}

}
