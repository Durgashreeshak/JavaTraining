package objects;

public class Employee {
	
	String name;
	int id;
	long salary;
	long cno;
	String address;
	String dept;
	String bG;

	public static void main(String[] args) {
		Employee chirag=new Employee();
		chirag.name="Chirag R Rai";
		chirag.id=101;
		chirag.salary=1000000l;
		chirag.cno=9876543210l;
		chirag.address="Puttur";
		chirag.bG="B+";
		
		System.out.println("Name:"+chirag.name);
		System.out.println("ID:"+chirag.id);
		System.out.println("Salary:"+chirag.salary);
		System.out.println("Contact number:"+chirag.cno);
		System.out.println("Address:"+chirag.address);
		System.out.println("Blood Group:"+chirag.bG);
		
		System.out.println("-----------------------");
		
		Employee ashith=new Employee();
		ashith.name="Ashith Rai";
		ashith.id=102;
		ashith.salary=1100000l;
		ashith.cno=7654321890l;
		ashith.address="Russia";
		ashith.bG="B-";
		
		System.out.println("Name:"+ashith.name);
		System.out.println("ID:"+ashith.id);
		System.out.println("Salary:"+ashith.salary);
		System.out.println("Contact number:"+ashith.cno);
		System.out.println("Address:"+ashith.address);
		System.out.println("Blood Group:"+ashith.bG);	
	}

}
