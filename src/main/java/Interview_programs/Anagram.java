package Interview_programs;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		String s1="listen";
		String s2="silent";
		
		boolean result=true;
		
		char[] s3=s1.toCharArray();
		char[] s4=s2.toCharArray();
		
		Arrays.sort(s3);
		Arrays.sort(s4);
		
		if(Arrays.equals(s3, s4))
		{
			result=true;
		}
		else
		{
			result=false;
		}
		
		System.out.println(result);

	}

}
