package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TC_007 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://ekamonline.com");
            driver.manage().window().maximize();

            List<WebElement> shopNowBtns = driver.findElements(By.xpath("//a[contains(text(),'Shop Now')]"));
            System.out.println("Shop Now buttons count: " + shopNowBtns.size());
        } finally {
            driver.quit();
        }
    }
}
