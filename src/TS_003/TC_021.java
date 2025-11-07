package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_021 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Click first product
      driver.findElement(By.xpath("(//div[contains(@class,'product-card')]//a)[1]")).click();

      // Print product page title
      System.out.println("Product details page: " + driver.getTitle());
    } finally {
      driver.quit();
    }
  }
}
