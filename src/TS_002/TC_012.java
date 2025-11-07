package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_012 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Check if product grid container is displayed
      boolean gridVisible = driver.findElement(By.xpath("//div[contains(@class,'product-grid')]")).isDisplayed();
      System.out.println("Product grid visible: " + gridVisible);
    } finally {
      driver.quit();
    }
  }
}
