package Interview_programs;

public class CountVowelsAndConstant {

	public static void main(String[] args) {
		
		String str="automation";
		int vowels=0;
		int constant=0;
		
		for(char c:str.toCharArray())
		{
			if("aeiou".contains(String.valueOf(c)))
			{
				vowels++;
			}
			else
			{
				constant++;
			}
		}
		
		System.out.println(vowels+"  "+constant);

	}

}
