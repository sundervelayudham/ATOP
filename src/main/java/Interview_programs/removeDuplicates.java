package Interview_programs;

import java.util.LinkedHashSet;
import java.util.Set;

public class removeDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String Str="Automation";
		
		Set<Character> set = new LinkedHashSet<>();
		
		for(char c:Str.toCharArray())
		{
			set.add(c);
		}
		
		for(char a:set)
		{
			System.out.println(a);
		}

	}

}
