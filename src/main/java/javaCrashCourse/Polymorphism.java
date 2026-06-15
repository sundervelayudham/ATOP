package javaCrashCourse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Polymorphism{
	
	int add(int a,int b) {
		int c = a+b;
		return c;
		
	}
	public Polymorphism()
	{
		System.out.println("Executing constructor");
	}
	static
	{
		System.out.println("Executing static");
	}
	static void sampleMethod()
	{
		int a =10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	 void set1(BankAccount sample1) {
		
	}
	void set1(ReturnTypes sample2) {
		
	}

	public static void main(String[] args) {
		
		Polymorphism p = new Polymorphism();
//		int Ans = p.add(2, 2);
		sampleMethod();
		System.out.println("Executing main");
		
		
//		WebDriver driver = new ChromeDriver();
		
		
		
	}

}
