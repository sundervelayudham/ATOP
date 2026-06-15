package testNG;

import org.testng.annotations.Test;

public class DependenciesManagement {
	@Test
	public void secondary()
	{
		System.out.println("SSLC");
		
	}
	@Test(dependsOnMethods = "secondary")
	public void higherSecondary()
	{
		System.out.println("HSLC");
	}
	@Test(dependsOnMethods = "higherSecondary")
	public void college()
	{
		System.out.println("College");
	}

}
