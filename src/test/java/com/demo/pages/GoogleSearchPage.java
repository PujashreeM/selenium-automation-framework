package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class GoogleSearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By searchBox = By.name("q");
    private By searchResults = By.xpath("//div[@id='search']//h3"); // updated locator

    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // longer wait
    }

    // Enter text and press Enter
    public void enterSearchText(String text) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        box.clear();
        box.sendKeys(text, Keys.ENTER);
    }

    // Get first result text
    public String getFirstResultText() {
        List<WebElement> results = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(searchResults));

        if (results.isEmpty()) {
            throw new RuntimeException("❌ No search results found!");
        }

        // Print top 3 results for debugging
        for (int i = 0; i < Math.min(3, results.size()); i++) {
            System.out.println("Result " + (i + 1) + ": " + results.get(i).getText());
        }

        return results.get(0).getText();
    }
}
