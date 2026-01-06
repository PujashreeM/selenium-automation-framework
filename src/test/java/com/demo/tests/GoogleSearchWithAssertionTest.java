package com.demo.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class GoogleSearchWithAssertionTest {
//    WebDriver driver;
    WebDriverWait wait;
    WebDriver driver;   // ✅ declare driver at class level

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider(name = "searchData")
    public Object[][] searchData() {
        return new Object[][]{
                {"Selenium WebDriver", "Selenium"},
                {"TestNG tutorial", "TestNG"},
                {"Java Collections", "Java"}
        };
    }

    @Test(dataProvider = "searchData")
    public void testGoogleSearch(String searchTerm, String expectedKeyword) {
        driver.get("https://www.google.com");

        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys(searchTerm);
        searchBox.submit();

        // 🔑 wait until page title contains expected keyword
        wait.until(ExpectedConditions.titleContains(expectedKeyword));

        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains(expectedKeyword),
                "❌ Title does not contain expected keyword: " + expectedKeyword +
                        " | Actual title: " + pageTitle);

        System.out.println("✅ Search passed for: " + searchTerm);
    }
}
