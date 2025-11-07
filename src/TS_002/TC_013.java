package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_013 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Click a filter checkbox (e.g., scent)
      driver.findElement(By.xpath("//label[contains(text(),'Scent')]//input")).click();
      Thread.sleep(2000); // Wait for filter to apply

      System.out.println("Filter option applied.");
    } finally {
      driver.quit();
    }
  }
}
