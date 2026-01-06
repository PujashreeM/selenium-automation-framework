package com.demo.tests;

import com.demo.pages.DuckDuckGoSearchPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DuckDuckGoPOMTest {
    WebDriver driver;   // ✅ declare driver at class level

//    private WebDriver driver;
    private DuckDuckGoSearchPage searchPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://duckduckgo.com/");
        searchPage = new DuckDuckGoSearchPage(driver);
    }

    @Test
    public void searchTest() {
        searchPage.enterSearch("Selenium WebDriver");
        String firstResult = searchPage.getFirstResultText();
        System.out.println("First Result: " + firstResult);

        // Small validation
        Assert.assertTrue(firstResult.toLowerCase().contains("selenium"),
                "First result does not contain 'Selenium'");
    }
    @Test
    public void searchSeleniumTest() {
        searchPage.enterSearch("Selenium WebDriver");
        String firstResult = searchPage.getFirstResultText();
        Assert.assertTrue(firstResult.toLowerCase().contains("selenium"),
                "First result does not contain 'Selenium'");
    }

    @Test
    public void searchTestNGTest() {
        searchPage.enterSearch("TestNG Tutorial");
        String firstResult = searchPage.getFirstResultText();
        Assert.assertTrue(firstResult.toLowerCase().contains("testng"),
                "First result does not contain 'TestNG'");
    }

    @Test
    public void verifyPageTitleTest() {
        searchPage.enterSearch("Java Programming");
        String title = driver.getTitle();
        Assert.assertTrue(title.toLowerCase().contains("java programming"),
                "Page title does not contain 'Java Programming'");
    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
