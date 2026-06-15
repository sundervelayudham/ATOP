package testNG;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.nio.file.Files;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHrm {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Hexaware\\TALOS Utility\\JavaCABuild\\driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		try {
		driver.findElement(By.name("user")).sendKeys("Admin");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		
		
		  try {
		            PrintWriter writer = new PrintWriter(new FileWriter("error_log.txt", true));
		            writer.println("Error in opengoogle:");
		            e.printStackTrace(writer); // write full stack trace
		            writer.println("--------------------------------------------------");
		            writer.close();
		            System.out.println(new java.io.File("error_log.txt").getAbsolutePath());
		            String errormessage = Files.readString(Paths.get("error_log.txt"));
		            
		            if(errormessage.contains("NoSuchElementException")) {
		            	System.out.println("Locator issue");
		            }
		            else
		            {
		            	System.out.println("Other issue");
		            }
		        } catch (IOException io) {
		            io.printStackTrace();
		        }
		}

		

	}

}
