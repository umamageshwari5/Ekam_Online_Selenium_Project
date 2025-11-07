package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_040 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/account");
      driver.manage().window().maximize();

      boolean layoutHeader = driver.findElement(By.xpath("//h1[contains(text(),'Account')]")).isDisplayed();
      boolean layoutSections = driver.findElements(By.xpath("//section")).size() > 0;

      System.out.println("Account page header: " + layoutHeader);
      System.out.println("Account page sections found: " + layoutSections);
    } finally {
      driver.quit();
    }
  }
}
