package Test;

import com.microsoft.playwright.*;

public class Test1 {
  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(
          new BrowserType.LaunchOptions().setHeadless(false));
      BrowserContext context = browser.newContext();
      Page page = context.newPage();

      page.navigate("https://google.com");
      System.out.println("Title: " + page.title());

      context.close();
      browser.close();
    }
  }
}