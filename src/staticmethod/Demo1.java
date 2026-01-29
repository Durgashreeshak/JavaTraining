package staticmethod;

public class Demo1 {
	
	public static void Chingi() {
		System.out.println("I am a static method of class Demo1");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Chingi();
		
		Demo1.Chingi();//we are calling with classname as reference
		
		Demo1 d=new Demo1();
		
		d.Chingi(); // we are calling with object reference

	}

}
