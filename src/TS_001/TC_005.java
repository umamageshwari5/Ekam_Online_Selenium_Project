package TS_001;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_005 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\eclipse-workspace\\Ekam_Online_Selenium_Project\\Drivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://ekamonline.com");
            driver.manage().window().maximize();

            String title = driver.getTitle();
            System.out.println("Page title is: " + title);
        } finally {
            driver.quit();
        }
    }
}
