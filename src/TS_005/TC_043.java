package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_043 {
  public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
    WebDriver driver = new ChromeDriver();
    try {
      driver.get("https://ekamonline.com/checkout");
      driver.manage().window().maximize();

      // Fill shipping address form fields
      driver.findElement(By.id("checkout_shipping_address_first_name")).sendKeys("Uma");
      driver.findElement(By.id("checkout_shipping_address_last_name")).sendKeys("Mageshwari");
      driver.findElement(By.id("checkout_shipping_address_address1")).sendKeys("Hostel Street 123");
      driver.findElement(By.id("checkout_shipping_address_city")).sendKeys("Coimbatore");
      driver.findElement(By.id("checkout_shipping_address_zip")).sendKeys("641035");
      driver.findElement(By.id("checkout_shipping_address_phone")).sendKeys("9876543210");
      Thread.sleep(1000);

      System.out.println("Shipping address entered.");
    } finally {
      driver.quit();
    }
  }
}
