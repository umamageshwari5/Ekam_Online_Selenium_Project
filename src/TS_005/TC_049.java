package TS_005;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_049 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      // Example tracking – replace with real tracking link as required:
      driver.get("https://www.delhivery.com/tracking");
      driver.manage().window().maximize();

      System.out.println("Tracking page loaded.");
    } finally {
      driver.quit();
    }
  }
}
