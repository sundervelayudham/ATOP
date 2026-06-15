package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class SuiteExample {
	
	WebDriver driver;
	long starttime;
	long endtime;
	long totaltime;
	
	@BeforeSuite
	public void launchBrowser() {
		starttime = System.currentTimeMillis();
		System.setProperty("webdriver.chrome.driver", "C:\\Hexaware\\TALOS Utility\\JavaCABuild\\driver\\chromedriver.exe");
		driver = new ChromeDriver();
		
	}
	
	
	@Test
	public void opengoogle()
	{ 
		driver.get("https://www.google.co.in");
	}
	@Test
	public void openbing()
	{
		
		driver.get("www.bing.com");
	}
	@Test
	public void openfacebook()
	{
		
		driver.get("https://www.facebook.in");
	
	}
	@AfterSuite
	public void closebrowser()
	{
		driver.quit();
		endtime = System.currentTimeMillis();
		
		totaltime = endtime-starttime;
		System.out.println(totaltime);
	}

	

}
