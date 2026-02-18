
package com.capstone.pages;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PhotoDirectoryPage
{
    WebDriver driver;
    WebDriverWait wait;
    By searchBox = By.xpath("//input[@placeholder='Search photos']");
    By resultImages = By.cssSelector("main img");

    //  Constructor here
    public PhotoDirectoryPage(WebDriver driver) 
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // Searching image 
    public void searchImage(String keyword)
    {
        wait.until(ExpectedConditions.urlContains("/photos"));
        WebElement search = wait.until(
                ExpectedConditions.elementToBeClickable(searchBox));
        search.clear();
        search.sendKeys(keyword);
        search.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("search"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultImages));
    }

    // Verify images are displayed here 
    public boolean isImageDisplayed() 
    {
        List<WebElement> images = driver.findElements(resultImages);
        System.out.println("Result Images Count: " + images.size());
        return images.size() > 0;
    }
}