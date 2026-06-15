package javaCrashCourse;

public class StaticTypes {
	
	int a=10;
	
	static int b=20;

	public static void main(String [] args) {
	StaticTypes obj = new StaticTypes();
	StaticTypes obj2 = new StaticTypes();
	
	obj.a=11;
	System.out.println(obj.a);
	System.out.println(obj2.a);
	b=21;
	System.out.println(b);
	
	

	}

}
