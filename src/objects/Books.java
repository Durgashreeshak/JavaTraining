package objects;

public class Books {
	String name;
	int id;
	String author;
	String type;
	int pages;
	String publisher;

	public static void main(String[] args) {
		Books book1=new Books();
		book1.name="ABC";
		book1.id=101;
		book1.author="xyz";
		book1.type="Fictional";
		book1.pages=100;
		book1.publisher="Penguin";
		
		System.out.println("Book Name:"+book1.name);
		System.out.println("Book ID:"+book1.id);
		System.out.println("Book Author:"+book1.author);
		System.out.println("CBook type:"+book1.type);
		System.out.println("Pages:"+book1.pages);
		System.out.println("Publisher:"+book1.publisher);
		
		System.out.println("-----------------------");
		
		Books book2=new Books();
		book2.name="DEG";
		book2.id=102;
		book2.author="pqr";
		book2.type="Horrror";
		book2.pages=500;
		book2.publisher="Penguin";
		
		System.out.println("Book Name:"+book2.name);
		System.out.println("Book ID:"+book2.id);
		System.out.println("Book Author:"+book2.author);
		System.out.println("CBook type:"+book2.type);
		System.out.println("Pages:"+book2.pages);
		System.out.println("Publisher:"+book2.publisher);
		
		System.out.println("-----------------------");
		
		Books book3=new Books();
		book3.name="HIJ";
		book3.id=103;
		book3.author="lmn";
		book3.type="Romantic";
		book3.pages=700;
		book3.publisher="Penguin";
		
		System.out.println("Book Name:"+book3.name);
		System.out.println("Book ID:"+book3.id);
		System.out.println("Book Author:"+book3.author);
		System.out.println("CBook type:"+book3.type);
		System.out.println("Pages:"+book3.pages);
		System.out.println("Publisher:"+book3.publisher);

	}

}
