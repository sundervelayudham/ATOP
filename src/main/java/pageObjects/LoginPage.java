package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage {
	
	//using page Factory
	
	/*
	 * @FindBy(how=How.NAME,using="username") public static WebElement username;
	 * 
	 * @FindBy(name="password") public static WebElement password;
	 * 
	 * @FindBy(xpath="//button[@type='submit']") public static WebElement submit;
	 */
	
	//using without annotations
	public static WebElement username;
	public static WebElement password;
	public static WebElement submit;
	
	
	
	
	
	//username
//public  static WebElement username(WebDriver driver) {
//	
//	return driver.findElement(By.name("username"));
//	
//	
//}
//
//	
//	//password
//public  static WebElement password(WebDriver driver) {
//	return driver.findElement(By.name("password"));
//	
//}
//	
//	//submit
//public  static WebElement submit(WebDriver driver) {
//	
//	return driver.findElement(By.xpath("//button[@type='submit']"));
	
	

	
	

}
