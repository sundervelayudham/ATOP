package Interview_programs;

import java.util.HashMap;
import java.util.Map;

public class Words_Occurance {

	public static void main(String[] args) {
		
		String text="automation";
		
		Map<Character,Integer> map = new HashMap<>();
		
		for(char c:text.toCharArray())
		{
			if(map.containsKey(c))
			{
				int currentcount=map.get(c);
				map.put(c,currentcount+1);
			}
			else
			{
				map.put(c, 1);
			}
		}

		System.out.println(map);
	}

}
