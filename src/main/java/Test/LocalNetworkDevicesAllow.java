package Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class LocalNetworkDevicesAllow {
  public static void main(String[] args) {
    ChromeOptions options = new ChromeOptions();

    // Build profile prefs
    Map<String, Object> prefs = new HashMap<>();
    Map<String, Object> content = new HashMap<>();

    // 1 = Allow, 2 = Block, 0 = Ask
    content.put("local_network_devices", 1);

    // (Optional) If your flow also hits these prompts, auto-allow them:
    content.put("geolocation", 1);
    content.put("media_stream_mic", 1);
    content.put("media_stream_camera", 1);
    content.put("notifications", 1);

    prefs.put("profile.default_content_setting_values", content);
    options.setExperimentalOption("prefs", prefs);

    // Optional: cut down UI noise
    options.addArguments("--disable-notifications");

    WebDriver driver = new ChromeDriver(options);

    try {
      driver.get("https://ina-testing.notyetsecure.com"); // your page

      // Do your normal flow; the popup won’t appear when you click the button
      WebElement fetchBtn = driver.findElement(By.xpath("//button[text()='Fetch!']"));
      fetchBtn.click();

      // ... continue assertions here
    } finally {
      
    }
  }
}