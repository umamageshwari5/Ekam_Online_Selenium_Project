package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_041 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Add product to cart
      driver.findElement(By.xpath("(//button[contains(text(),'Add to Cart')])[1]")).click();
      Thread.sleep(1500);

      // Open cart summary page
      driver.findElement(By.xpath("//a[contains(@href,'/cart')]")).click();
      boolean summaryVisible = driver.findElement(By.xpath("//div[contains(@class,'cart__summary')]")).isDisplayed();
      System.out.println("Cart summary visible: " + summaryVisible);
    } finally {
      driver.quit();
    }
  }
}
