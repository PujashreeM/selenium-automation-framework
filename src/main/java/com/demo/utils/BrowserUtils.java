package com.demo.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class BrowserUtils {

    // Scroll to element
    public static void scrollToElement(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // JS click
    public static void jsClick(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // Scroll down
    public static void scrollDown(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 400);");
    }

    // Scroll up
    public static void scrollUp(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -400);");
    }

    // Refresh page
    public static void refresh(WebDriver driver) {
        driver.navigate().refresh();
    }

    // Wait until page fully loads (JS ready state)
    public static void waitForPageLoad(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(
                (ExpectedCondition<Boolean>) wd ->
                        ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete")
        );
    }

    // Switch to new window
    public static void switchToNewWindow(WebDriver driver) {
        String current = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();

        for (String h : handles) {
            if (!h.equals(current)) {
                driver.switchTo().window(h);
                break;
            }
        }
    }

    // Switch back to main window
    public static void switchToMainWindow(WebDriver driver, String mainWindow) {
        driver.switchTo().window(mainWindow);
    }

    // Action click
    public static void actionClick(WebDriver driver, WebElement element) {
        new Actions(driver).moveToElement(element).click().perform();
    }

    // Get page title
    public static String getPageTitle(WebDriver driver) {
        return driver.getTitle();
    }
}
