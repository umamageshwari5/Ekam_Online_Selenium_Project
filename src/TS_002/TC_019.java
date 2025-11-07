package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class TC_019 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://ekamonline.com/collections/candles");
            driver.manage().window().maximize();

            // Find banner images on collection page
            List<WebElement> images = driver.findElements(By.xpath("//div[contains(@class,'collection-banner')]//img"));

            System.out.println("Collection page banner images count: " + images.size());
        } finally {
            driver.quit();
        }
    }
}
