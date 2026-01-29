package typeCasting;

public class NarrowingDemo {

	public static void main(String[] args) {
		long l=123456789123l;
		int i=(int)l;
		System.out.println(i);
		
		int a1=123;
		char c=(char)a1;
		System.out.println(c);
		
		double d=62.567d;
		int a3=(int)d;
		System.out.println(a3+"%");
	}

}
