package TS_005;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_050 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/checkout");
      driver.manage().window().maximize();

      // Open policy page (e.g., Shipping policy) from checkout
      driver.get("https://ekamonline.com/pages/shipping-delivery-policy");
      System.out.println("Policy page loaded: " + driver.getTitle());
    } finally {
      driver.quit();
    }
  }
}
