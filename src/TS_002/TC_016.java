package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_016 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Verify "Add to Cart" button is visible in first product card
      boolean addToCartVisible = driver.findElement(By.xpath("(//button[contains(text(),'Add to Cart')])[1]")).isDisplayed();
      System.out.println("Add to Cart button visible: " + addToCartVisible);
    } finally {
      driver.quit();
    }
  }
}
