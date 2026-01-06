package com.demo.tests;

import com.demo.pages.GoogleSearchPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GooglePOMTest {
    WebDriver driver;   // ✅ declare driver at class level

//    private WebDriver driver;
    private GoogleSearchPage googlePage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://www.google.com");
        googlePage = new GoogleSearchPage(driver);
    }

    @Test
    public void searchTest() {
        String searchQuery = "Selenium WebDriver";
        googlePage.enterSearchText(searchQuery);

        String firstResult = googlePage.getFirstResultText();

        System.out.println("✅ First result: " + firstResult);
        Assert.assertTrue(firstResult.toLowerCase().contains("selenium"),
                "❌ First search result does not contain expected text!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
