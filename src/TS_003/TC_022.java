package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class TC_022 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      driver.findElement(By.xpath("(//div[contains(@class,'product-card')]//a)[1]")).click();

      // Find product images
      List<WebElement> images = driver.findElements(By.xpath("//div[contains(@class,'product-gallery')]//img"));
      System.out.println("Product images found: " + images.size());
    } finally {
      driver.quit();
    }
  }
}
