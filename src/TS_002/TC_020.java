package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TC_020 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/collections/candles");
      driver.manage().window().maximize();

      // Scroll to footer for footer links to load
      WebElement footer = driver.findElement(By.xpath("//*[@id='shopify-section-footer']/footer"));
      ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footer);
      Thread.sleep(2000);

      // Collect and count footer links
      List<WebElement> footerLinks = footer.findElements(By.tagName("a"));
      System.out.println("Footer links on collection page: " + footerLinks.size());
    } finally {
      driver.quit();
    }
  }
}
