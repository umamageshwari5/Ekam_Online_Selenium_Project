package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_030 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      driver.findElement(By.xpath("(//div[contains(@class,'product-card')]//a)[1]")).click();

      // Click on "Add to Wishlist" (assuming a heart icon or wishlist button present)
      driver.findElement(By.xpath("//button[contains(@class,'wishlist')]")).click();
      Thread.sleep(1000);

      System.out.println("Wishlist button clicked.");
    } finally {
      driver.quit();
    }
  }
}
