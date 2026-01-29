package nonStaticMethod;

public class AsciiValue {
	
	public void ascii() {
		System.out.println("Character "+"Ascii");
		for(int i=48;i<=122;i++) {
			if(i>=48 && i<=57 || i>=65 && i<=90 && i<=122)
			System.out.println((char)i   +"       :-  "+i);
		}
	}

}
