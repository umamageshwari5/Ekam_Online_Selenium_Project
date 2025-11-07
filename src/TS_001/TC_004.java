package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TC_004 {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://ekamonline.com");
            driver.manage().window().maximize();

            WebElement footer = driver.findElement(By.xpath("//*[@id='shopify-section-footer']/footer"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footer);

            Thread.sleep(2000);

            List<WebElement> footerLinks = footer.findElements(By.tagName("a"));
            System.out.println("Footer links count: " + footerLinks.size());
        } finally {
            driver.quit();
        }
    }
}
