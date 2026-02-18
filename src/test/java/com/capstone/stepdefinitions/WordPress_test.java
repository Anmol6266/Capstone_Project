package com.capstone.stepdefinitions;
import com.capstone.base.BaseTest;
import com.capstone.pages.GetWordPressPage; // Changed colon to semicolon
import com.capstone.pages.HomePage; // Changed colon to semicolon
import com.capstone.pages.PhotoDirectoryPage; // Changed colon to semicolon
import org.testng.Assert; // Changed colon to semicolon
import org.testng.annotations.Test;


public class WordPress_test extends BaseTest 
   { 
    @Test
    public void verifyWordPressFunctionalities() 
    {
        setup();  // calling setup() to BaseTest handles driver initialization

        // Initialize Home Page  here 
        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.getTitle().contains("WordPress"),
                "Title does not contain WordPress");       //  Verify Title here

        home.clickGetWordPress();     // finding  to Get WordPress Page
        GetWordPressPage getPage = new GetWordPressPage(driver); // Fixed missing '='

        // Verifying  Heading
        String heading = getPage.verifyText(); // Fixed missing '='
        Assert.assertTrue(heading.contains("Get WordPress"),
                "Get WordPress heading mismatch");
 
        driver.navigate().back();

        home.clickPhotoDirectory();    // photo directory 
        PhotoDirectoryPage photo = new PhotoDirectoryPage(driver); // Fixed missing '='

        photo.searchImage("Lakes");  // searching and verifying images here 
        Assert.assertTrue(photo.isImageDisplayed(),
                "Images are not displayed");

        // closing browser 
        tearDown();
    }
}