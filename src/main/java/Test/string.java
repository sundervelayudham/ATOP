package Test;

public class string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//String buffer and String Builder and String
		
		//string - immutable
		
		String s = "Sunder";  // string literal
		String a = new String("Sunder");
		
		//string buffer - mutable ,Synchronised(access single thread at a time)
		
		
		StringBuffer sb = new StringBuffer("Test");
		
		System.out.println("Original String literal:  "+s);
		System.out.println("Added words  "+s.concat("Mr"));
		System.out.println("After added  "+s);
		System.out.println("************************************");
		System.out.println("Original Stringbuffer:  "+sb);
		System.out.println("Added words  "+sb.append("Mr"));
		System.out.println("After added  "+sb);
		
		//String Builder- mutable, non-synchronized(access multiple threads)
		
		

	}

}
