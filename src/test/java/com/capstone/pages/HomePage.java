
package com.capstone.pages;
import org.openqa.selenium.WebDriver;
public class HomePage 
  {
    WebDriver driver;
    //this one is a  Constructor
    public HomePage(WebDriver driver) 
    {
        this.driver = driver;
    }
    public String getTitle() {
        return driver.getTitle();
    }
    public void clickGetWordPress() {
        driver.get("https://wordpress.org/download/");
    }
    public void clickPhotoDirectory() {
        driver.get("https://wordpress.org/photos/");
    }
}