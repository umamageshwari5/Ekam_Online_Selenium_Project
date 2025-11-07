package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_046 {
  public static void main(String[] args) {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      // Simulate navigation after payment -- adjust to your final confirmation page
      driver.get("https://ekamonline.com/checkout/order-confirmation");
      driver.manage().window().maximize();

      boolean confirmationVisible = driver.findElement(By.xpath("//h1[contains(text(),'Thank you')]")).isDisplayed();
      System.out.println("Order confirmation shown: " + confirmationVisible);
    } finally {
      driver.quit();
    }
  }
}
