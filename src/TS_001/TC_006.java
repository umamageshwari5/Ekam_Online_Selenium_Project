package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_006 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://ekamonline.com");
            driver.manage().window().maximize();

            boolean promoVisible = driver.findElement(By.xpath("//div[contains(@class,'promo-banner')]")).isDisplayed();
            System.out.println("Promotional banner visible: " + promoVisible);
        } finally {
            driver.quit();
        }
    }
}
