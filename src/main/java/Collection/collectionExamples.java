package Collection;

import java.util.Arrays;

public class collectionExamples {

	public static void main(String[] args) {
		
		int [] a = new int[5];
		
		int temp=0;
		for(int b=0;b<a.length;b++)
		{
			a [b] =temp+1;
			temp=a[b];
		}
		
		a[0]=1;
		System.out.println(Arrays.toString(a));
		System.out.println(a.clone());
		System.out.println(a.equals(a));
		System.out.println(a.toString());

	}

}
