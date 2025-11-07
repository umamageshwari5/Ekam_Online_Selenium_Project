package TS_001;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_001 {
  public static void main(String[] args) {
    // Set ChromeDriver path
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com");
      driver.manage().window().maximize();
      System.out.println("Homepage loaded, title: " + driver.getTitle());
    } finally {
      driver.quit();
    }
  }
}
