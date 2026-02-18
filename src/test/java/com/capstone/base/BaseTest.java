package com.capstone.base;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest
{
    public static WebDriver driver;
    public void setup()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://wordpress.org/");
    }
    public void tearDown()
    {
       if (driver != null)
        {
            driver.quit();
        }
    }
}