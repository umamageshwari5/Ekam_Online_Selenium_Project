package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_044 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/checkout");
      driver.manage().window().maximize();

      // Check that payment gateway options are visible
      boolean gatewayVisible = driver.findElement(By.xpath("//div[contains(@class,'payment-gateway')]")).isDisplayed();
      System.out.println("Payment gateway options visible: " + gatewayVisible);
    } finally {
      driver.quit();
    }
  }
}
