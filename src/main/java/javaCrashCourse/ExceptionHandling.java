package javaCrashCourse;

public class ExceptionHandling {
	
	static String bird;

	public static void main(String[] args) {
		try{
		System.out.println(bird.length());
		}
		catch(Exception e){
			
			System.out.println("These error is cause due to value is null for bird");
			
		}
		

	}

}
