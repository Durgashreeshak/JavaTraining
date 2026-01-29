package constructorChaining;

public class Student {
	int id;
	String name;
	int age;
	String department;
	String address;
	char sec;
	String bloodGroup;
	String gender;
	String dateOfBirth;
	
	Student(){
		System.out.println("This is a no argument constructor");
	}
	

	Student(String name) {
		this();
		this.name = name;
	}
	

	Student(int id, String name) {
		this(name);
		this.id = id;
	}
	
	Student(int id, String name, int age) {
		this(id,name);
		this.age = age;
	}
	
	public Student(int id, String name, int age, String department) {
		this(id,name,age);
		this.department = department;
	}
	
	Student(int id, String name, int age, String department, String address) {
		this(id,name,age,department);
		this.address = address;
	}
	
	Student(int id, String name, int age, String department, String address, char sec) {
		this(id,name,age,department,address);
		this.sec = sec;
	}
	
	Student(int id, String name, int age, String department, String address, char sec, String bloodGroup) {
		this(id,name,age,department,address,sec);
		this.bloodGroup = bloodGroup;
	}
	
	Student(int id, String name, int age, String department, String address, char sec, String bloodGroup,String gender)
	{
		this(id,name,age,department,address,sec,bloodGroup);
		this.gender = gender;
	}

	Student(int id, String name, int age, String department, String address, char sec, String bloodGroup,
			String gender,String dateOfBirth) {
		this(id,name,age,department,address,sec,bloodGroup);
		this.dateOfBirth = dateOfBirth;
	}
	
	void printstudentData() {
		System.out.println("Details of Student: "+name);
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Department:"+department);
		System.out.println("Address:"+address);
		System.out.println("Section:"+sec);
		System.out.println("Blood Group:"+bloodGroup);
		System.out.println("Gender:"+gender);
		System.out.println("DOB:"+dateOfBirth);
	}

	public static void main(String[] args) {
		Student chirag=new Student(101,"Chirag",21,"AIML");
		chirag.printstudentData();

	}

}





