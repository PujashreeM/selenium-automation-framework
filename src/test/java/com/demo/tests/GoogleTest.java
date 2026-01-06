package com.demo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class GoogleTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        // ChromeOptions to avoid some common issues
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // maximize window
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.get("https://www.google.com");
    }

    @Test
    public void searchGoogleTest1() {
        try {
            // Wait for search box
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
            searchBox.sendKeys("Selenium WebDriver");
            searchBox.submit();

            // Wait for search results (example: h3 tags)
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3")));

            System.out.println("Test1 Passed: Search results visible");
        } catch (Exception e) {
            System.err.println("Test1 Failed: " + e.getMessage());
        }
    }

    @Test
    public void searchGoogleTest2() {
        try {
            driver.get("https://www.google.com");

            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
            searchBox.sendKeys("Apache Maven");
            searchBox.submit();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3")));

            System.out.println("Test2 Passed: Search results visible");
        } catch (Exception e) {
            System.err.println("Test2 Failed: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
