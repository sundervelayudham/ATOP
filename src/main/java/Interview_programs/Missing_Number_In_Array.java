package Interview_programs;

public class Missing_Number_In_Array {
	
	public static void main(String[] args) {
		int arr[]= {1,2,3,5};
		int n=5;
		
		int sum=n * ( n + 1 ) / 2;
		int actual=0;
		
		for(int num:arr)
		{
			actual=actual+num;
		}
		int org = sum-actual;
		System.out.println(sum);
		System.out.println(actual);
		System.out.println(org);
	}

}
