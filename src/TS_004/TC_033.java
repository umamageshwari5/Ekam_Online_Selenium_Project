package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_033 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/account/login");
      driver.manage().window().maximize();

      driver.findElement(By.id("CustomerEmail")).sendKeys("invalid@test.com");
      driver.findElement(By.id("CustomerPassword")).sendKeys("invalidpass");
      driver.findElement(By.xpath("//button[@type='submit']")).click();

      boolean errorVisible = driver.findElement(By.xpath("//div[contains(@class,'errors')]")).isDisplayed();
      System.out.println("Login error visible: " + errorVisible);
    } finally {
      driver.quit();
    }
  }
}
