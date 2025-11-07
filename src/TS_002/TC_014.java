package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TC_014 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Select sort dropdown and choose "Price: Low to High"
      Select sortSelect = new Select(driver.findElement(By.name("sort_by")));
      sortSelect.selectByVisibleText("Price: Low to High");
      Thread.sleep(2000);

      System.out.println("Sorting applied.");
    } finally {
      driver.quit();
    }
  }
}
