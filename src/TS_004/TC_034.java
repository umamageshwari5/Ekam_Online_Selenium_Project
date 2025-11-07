package TS_004;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_034 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/account/forgot-password");
      driver.manage().window().maximize();

      System.out.println("Password reset page loaded, title: " + driver.getTitle());
    } finally {
      driver.quit();
    }
  }
}
