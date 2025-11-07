package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_017 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Click next page pagination control (if exists)
      driver.findElement(By.xpath("//a[contains(@class,'pagination__next')]")).click();
      Thread.sleep(2000);

      System.out.println("Pagination next clicked.");
    } finally {
      driver.quit();
    }
  }
}
