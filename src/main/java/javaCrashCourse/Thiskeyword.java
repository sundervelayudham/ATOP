package javaCrashCourse;

public class Thiskeyword {
	
	String name;
	
	Thiskeyword()
	{
		System.out.println("Hello");
	}
	
	void setname(String name) {
		
		this.name = name;
		System.out.println("display");
	}

	public static void main(String[] args) {
		
		Thiskeyword t = new Thiskeyword();
		t.setname("mark");
		
		

	}

}
