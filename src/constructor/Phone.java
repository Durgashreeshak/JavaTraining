package constructor;

public class Phone {
	String name;
	int displaysize;
	int fc;
	int bc;
	String colour;
	
	Phone(String name,int displaysize,int fc,int bc,String colour){
		this.name=name;
		this.displaysize=displaysize;
		this.fc=fc;
		this.bc=bc;
		this.colour=colour;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Phone redmi= new Phone("Redmi 14 c",14,500,1080,"Black");
		System.out.println(redmi.name);
		System.out.println(redmi.displaysize);
		System.out.println(redmi.fc);
		System.out.println(redmi.bc);
		System.out.println(redmi.colour);
		System.out.println("----------------");
		
		Phone samsung= new Phone("Samsung galaxy",15,600,150,"Blue");
		System.out.println(samsung.name);
		System.out.println(samsung.displaysize);
		System.out.println(samsung.fc);
		System.out.println(samsung.bc);
		System.out.println(samsung.colour);


	}

}
