package TS_002;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_011 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      // Open Candles collection page
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Print page title to confirm loaded
      System.out.println("Collection page title: " + driver.getTitle());
    } finally {
      driver.quit();
    }
  }
}
