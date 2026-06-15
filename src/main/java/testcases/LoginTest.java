package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import pageObjects.LoginPage;

public class LoginTest {
//	public static WebElement username;
//	public static WebElement password;
//	public static WebElement submit;
	
	@Test
	public void test() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Hexaware\\TALOS Utility\\JavaCABuild\\driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		PageFactory.initElements(driver, LoginPage.class);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Thread.sleep(5000);
		
		/*
		 * username.sendKeys("Admin"); password.sendKeys("admin123"); submit.click();
		 */
		
		LoginPage.username.sendKeys("Admin");
		LoginPage.password.sendKeys("admin123");
		LoginPage.submit.submit();
		
		
	}

}
