package TS_002;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_018 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Get and print page title
      System.out.println("Page title: " + driver.getTitle());
    } finally {
      driver.quit();
    }
  }
}
