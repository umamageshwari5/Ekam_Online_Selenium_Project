package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_028 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      driver.findElement(By.xpath("(//div[contains(@class,'product-card')]//a)[1]")).click();

      boolean reviewsVisible = driver.findElement(By.xpath("//div[contains(@class,'reviews')]")).isDisplayed();
      System.out.println("Reviews section visible: " + reviewsVisible);
    } finally {
      driver.quit();
    }
  }
}
