package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TC_003 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://ekamonline.com");
            driver.manage().window().maximize();

            List<WebElement> menuItems = driver.findElements(By.xpath("//nav[contains(@class,'site-nav')]//a"));
            System.out.println("Navigation menu count: " + menuItems.size());
        } finally {
            driver.quit();
        }
    }
}
