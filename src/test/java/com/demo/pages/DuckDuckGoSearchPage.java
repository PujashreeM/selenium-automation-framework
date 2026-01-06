package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DuckDuckGoSearchPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By searchBox = By.id("searchbox_input");
    private By firstResult = By.cssSelector("a[data-testid='result-title-a']");

    // Constructor
    public DuckDuckGoSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Actions
    public void enterSearch(String query) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        box.clear();
        box.sendKeys(query);
        box.submit();
    }

    public String getFirstResultText() {
        WebElement result = wait.until(ExpectedConditions.presenceOfElementLocated(firstResult));
        return result.getText();
    }
}
