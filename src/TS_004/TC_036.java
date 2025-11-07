package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_036 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/account/login");
      driver.manage().window().maximize();
      driver.findElement(By.id("CustomerEmail")).sendKeys("umamagesh1301@gmail.com");
      driver.findElement(By.id("CustomerPassword")).sendKeys("TestData1234");
      driver.findElement(By.xpath("//button[@type='submit']")).click();

      driver.get("https://ekamonline.com/account");
      driver.findElement(By.xpath("//input[@name='firstName']")).clear();
      driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("NewName");
      driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();

      System.out.println("Profile info updated.");
    } finally {
      driver.quit();
    }
  }
}
