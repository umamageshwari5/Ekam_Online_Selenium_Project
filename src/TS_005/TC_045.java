package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_045 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/checkout");
      driver.manage().window().maximize();

      // Enter promo code if input exists
      driver.findElement(By.id("checkout_discount_code")).sendKeys("TESTCODE");
      driver.findElement(By.xpath("//button[contains(text(),'Apply')]")).click();
      Thread.sleep(1000);

      System.out.println("Promo code applied.");
    } finally {
      driver.quit();
    }
  }
}
