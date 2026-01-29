package objects;

public class Student {
	String name;
	int age;
	String gf;
	String department;
	String address;
	long cno;
	int id;

	public static void main(String[] args) {
		
		Student chirag=new Student();
		
		System.out.println(chirag);
		System.out.println(chirag.name);
		chirag.name="Chirag Rai";
		System.out.println(chirag.name);
	
	}

}
