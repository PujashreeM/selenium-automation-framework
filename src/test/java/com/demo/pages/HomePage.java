package com.demo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Logger logger = LogManager.getLogger(HomePage.class);

    @FindBy(xpath = "//h1[text()='Logged In Successfully']")
    private WebElement successHeader;

    @FindBy(xpath = "//a[text()='Log out']")
    private WebElement logoutButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        logger.info("HomePage initialized");
    }

    public boolean isLoginSuccess() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successHeader));
            return successHeader.isDisplayed();
        }
        catch (Exception e) {
            logger.warn("Login success message not found.");
            return false;
        }
    }

    public void clickLogout() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
            logger.info("Logout clicked successfully");
        } catch (Exception e) {
            logger.error("Logout button not found or not clickable");
        }
    }
}
