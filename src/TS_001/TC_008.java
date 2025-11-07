package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_008 {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://ekamonline.com");
            driver.manage().window().maximize();

            driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys("candle" + Keys.ENTER);
            Thread.sleep(2000);

            boolean resultsExist = driver.findElements(By.xpath("//div[contains(@class,'product-grid')]//div[contains(@class,'product-item')]")).size() > 0;
            System.out.println("Search results found: " + resultsExist);
        } finally {
            driver.quit();
        }
    }
}
