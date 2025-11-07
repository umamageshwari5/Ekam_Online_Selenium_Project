package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_039 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/account/login");
      driver.manage().window().maximize();
      driver.findElement(By.id("CustomerEmail")).sendKeys("umamagesh1301@gmail.com");
      driver.findElement(By.id("CustomerPassword")).sendKeys("TestData1234");
      driver.findElement(By.xpath("//button[@type='submit']")).click();

      driver.findElement(By.xpath("//a[contains(text(),'Logout')]")).click();
      boolean loginVisible = driver.findElement(By.id("CustomerEmail")).isDisplayed();
      System.out.println("Logout redirect to login: " + loginVisible);
    } finally {
      driver.quit();
    }
  }
}
