package operator;

public class incrementalOp {

	public static void main(String[] args) {
		int a=10;
		int b=a++;
		System.out.println(a);
		System.out.println(b);
		
		a=11;
		b= a++ + a++;
		
		System.out.println(b);
		
		int d=10;
		int f=d++*++d+17+(++d)+d++-14*3;
		System.out.println(f);

		int e=10;
		int g=e++ * e++ +17+(++e)+ ++e-14*3;
		System.out.println(g);

		int j=2,k=3;
		int l=j++ + ++k + k++ + ++j;
		System.out.println(j);
		System.out.println(k);
		System.out.println(l);

		
	}

}
