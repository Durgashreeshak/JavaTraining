package nonStaticMethod;
import java.util.Scanner;
public class RangePrinrEven {
	public void evenRange(int start,int end) {
		for(int i=start;i<=end;i++) {
			if(i%2==0)  {                  //if((i&1)==0)
				                              //System.out.print(i+",");
				if(i==end || i==end-1) 
				{
					System.out.print(i+".");
				}
				else
				{
					System.out.print(i+",");	
				}
		}
		}
		}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the start point:");
		int start=sc.nextInt();
		System.out.println("Enter the end point:");
		int end=sc.nextInt();
		RangePrinrEven re=new RangePrinrEven();
		re.evenRange(start, end);
	}
}

