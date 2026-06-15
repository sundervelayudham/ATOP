package Interview_programs;

public class palindrome {

	public static void main(String[] args) {
		
		String a = "madam";
		String res="";
		
		for(int i=a.length()-1;i>=0;i--)
		{
			res=res+a.charAt(i);
		}
		if(res.equals(a))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not a palindrome");
		}
	}

}
