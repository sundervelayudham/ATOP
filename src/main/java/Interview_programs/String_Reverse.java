package Interview_programs;

public class String_Reverse {

	public static void main(String[] args) {
		
		String a = "Sunder";
		
		String res="";
		
		
		for(int i=a.length()-1;i>=0;i--)
		{
			res=res+a.charAt(i);
		}
		System.out.println(res);
	



StringBuilder s = new StringBuilder(a);
System.out.println(s.reverse().toString());





	}

}
