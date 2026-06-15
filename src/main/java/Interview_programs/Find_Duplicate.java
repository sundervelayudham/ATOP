package Interview_programs;

import java.util.HashSet;
import java.util.Set;

public class Find_Duplicate {

	public static void main(String[] args) {
		int a[]= {1,2,3,2,1,1};
		
		Set<Integer> seen = new HashSet<>();
		Set<Integer> duplicate = new HashSet<>();
		
		for(int num:a)
		{
			if(seen.contains(num))
			{
				duplicate.add(num);
			}
			else
			{
				seen.add(num);
			}
		}
		
		System.out.println(duplicate);

	}

}
