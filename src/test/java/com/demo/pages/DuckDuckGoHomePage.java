package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DuckDuckGoHomePage {

    private WebDriver driver;
    private WebDriverWait wait;
    // In DuckDuckGoHomePage.java
    private By resultsContainer = By.id("links"); // DuckDuckGo results container

    public boolean isResultsDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(resultsContainer)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    // Locators
    private By searchBoxById = By.id("search_form_input_homepage");
    private By searchBoxByName = By.name("q"); // fallback if ID changes

    public DuckDuckGoHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToHomePage() {
        driver.get("https://duckduckgo.com");
    }

    public void search(String text) {
        WebElement searchBox;

        // Try first with ID
        try {
            searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBoxById));
        } catch (Exception e) {
            // Fallback to name locator
            searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBoxByName));
        }


        searchBox.clear();
        searchBox.sendKeys(text);
        searchBox.submit();


    }
}
