package objects;

public class FlipcartEndUsers {
	
	String name;
	long cno;
	String email;
	String address;
	String product;
	int price;
	
	public static void main(String[] args) {
		
		FlipcartEndUsers user1=new FlipcartEndUsers();
		user1.name="Chirag R Rai";
		user1.cno=9876543210l;
		user1.email="abc@gmail.com";
		user1.address="Puttur";
		user1.product="ABC";
		user1.price=1000;
		
		System.out.println("Name:"+user1.name);
		System.out.println("Contact number:"+user1.cno);
		System.out.println("Email address:"+user1.email);
		System.out.println("Address:"+user1.address);
		System.out.println("Product name:"+user1.product);
		System.out.println("Product price:"+user1.price);
		
		System.out.println("---------------------------");
		
		FlipcartEndUsers user2=new FlipcartEndUsers();
		user2.name="Durgashreesha K";
		user2.cno=765432189l;
		user2.email="def@gmail.com";
		user2.address="Nagara";
		user2.product="DEF";
		user2.price=500;
		
		System.out.println("Name:"+user2.name);
		System.out.println("Contact number:"+user2.cno);
		System.out.println("Email address:"+user2.email);
		System.out.println("Address:"+user2.address);
		System.out.println("Product name:"+user2.product);
		System.out.println("Product price:"+user2.price);
		
		System.out.println("---------------------------");
		
		FlipcartEndUsers user3=new FlipcartEndUsers();
		user3.name="Poojith";
		user3.cno=654321890l;
		user3.email="ghi@gmail.com";
		user3.address="Sullia";
		user3.product="GHI";
		user3.price=2500;
		
		System.out.println("Name:"+user3.name);
		System.out.println("Contact number:"+user3.cno);
		System.out.println("Email address:"+user3.email);
		System.out.println("Address:"+user3.address);
		System.out.println("Product name:"+user3.product);
		System.out.println("Product price:"+user3.price);
		
		System.out.println("---------------------------");
		
		FlipcartEndUsers user4=new FlipcartEndUsers();
		user4.name="Saavan";
		user4.cno=9342536468l;
		user4.email="jkl@gmail.com";
		user4.address="America";
		user4.product="JKL";
		user4.price=10000000;
		
		System.out.println("Name:"+user4.name);
		System.out.println("Contact number:"+user4.cno);
		System.out.println("Email address:"+user4.email);
		System.out.println("Address:"+user4.address);
		System.out.println("Product name:"+user4.product);
		System.out.println("Product price:"+user4.price);
		
		
	}

}
