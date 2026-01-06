package com.demo.tests;

import com.demo.pages.DuckDuckGoHomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DuckDuckGoDataDrivenTest {

    WebDriver driver;
    DuckDuckGoHomePage duckPage;

    @BeforeMethod
    public void setUp() {
        // Make sure geckodriver is in PATH or specify its location
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        duckPage = new DuckDuckGoHomePage(driver);
        duckPage.goToHomePage();
    }

    @DataProvider(name = "searchData")
    public Object[][] getData() {
        return new Object[][] {
                {"Selenium WebDriver"},
                {"TestNG DataProvider"},
                {"DuckDuckGo Search"}
        };
    }

    @Test(dataProvider = "searchData")
    public void testDuckDuckGoSearch(String keyword) {
        duckPage.search(keyword);
        // You can add assertions here if needed
        Assert.assertTrue(duckPage.isResultsDisplayed(), "Search results not displayed for: " + keyword);

    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
