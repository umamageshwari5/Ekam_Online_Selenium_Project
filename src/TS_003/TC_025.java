package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_025 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      driver.findElement(By.xpath("(//div[contains(@class,'product-card')]//a)[1]")).click();

      // Click quantity increment
      driver.findElement(By.xpath("//button[contains(@class,'quantity__button--plus')]")).click();
      Thread.sleep(500);

      // Click quantity decrement
      driver.findElement(By.xpath("//button[contains(@class,'quantity__button--minus')]")).click();
      Thread.sleep(500);

      System.out.println("Quantity buttons tested.");
    } finally {
      driver.quit();
    }
  }
}
