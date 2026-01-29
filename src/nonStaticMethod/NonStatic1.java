package nonStaticMethod;

public class NonStatic1 {
	
	public void Demo() {
		System.out.println("Non ststic method from class NonStatic1");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Demo();  We cant access directly that non static method
		// NonStstic.Demo();
		NonStatic1 ns=new NonStatic1();
		ns.Demo();
		

	}

}
