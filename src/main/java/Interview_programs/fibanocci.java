package Interview_programs;

public class fibanocci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int a=0;
		int b=1;
		for(int i=0;i<n;i++)
		{
			System.out.println(a + " ");
			int temp=a+b;
			a=b;
			b=temp;
		}
	}
}