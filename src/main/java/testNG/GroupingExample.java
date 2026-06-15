package testNG;

import org.testng.annotations.Test;

public class GroupingExample {
	@Test(groups= {"Apple"})
	public void apple() {
		System.out.println("Apple");
	}
	@Test(groups= {"Andriod"})
	public void samsung() {
		System.out.println("samsung");
	}
	@Test(groups= {"Andriod"})
	public void oppo() {
		System.out.println("oppo");
	}
	@Test(groups= {"Andriod"})
	public void vivo() {
		System.out.println("Vivo");
	}

}
