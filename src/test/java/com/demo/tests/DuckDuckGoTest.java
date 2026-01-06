package com.demo.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class DuckDuckGoTest {
    WebDriver driver;   // ✅ declare driver at class level

//    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        // Selenium Manager automatically sets up ChromeDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // explicit wait
    }

    @Test
    public void testDuckDuckGoSearch() {
        // Open DuckDuckGo
        driver.get("https://duckduckgo.com/");

        // Find search box
        WebElement searchBox = driver.findElement(By.name("q"));

        // Type a query
        searchBox.sendKeys("Selenium WebDriver");

        // Submit the search
        searchBox.submit();

        // Wait until title contains "Selenium WebDriver"
        wait.until(ExpectedConditions.titleContains("Selenium WebDriver"));

        // Assert that page title contains search term
        String title = driver.getTitle();
        System.out.println("Title from DuckDuckGo: " + title);
        Assert.assertTrue(title.contains("Selenium WebDriver"),
                "Expected title to contain 'Selenium WebDriver', but got: " + title);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
