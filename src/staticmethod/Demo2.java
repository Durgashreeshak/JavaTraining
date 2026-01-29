package staticmethod;

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo1.Chingi();
		
		// Chingi(); in another class we cant call directly		
		Demo1 d= new Demo1();
		
		d.Chingi();

	}

}
