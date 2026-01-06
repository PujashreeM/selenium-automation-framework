package com.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPage {
    WebDriver driver;

    // Locators
    @FindBy(xpath = "//h1[contains(text(),'My Orders')]")
    WebElement ordersHeader;

    @FindBy(xpath = "//button[contains(text(),'Track Order')]")
    WebElement trackOrderButton;

    // Constructor
    public OrderPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public boolean isOrdersHeaderDisplayed() {
        return ordersHeader.isDisplayed();
    }

    public void navigateToOrders() {
        // For now we assume user lands here after login →
        // if navigation link is needed, we can add it later
        System.out.println("Navigated to My Orders page");
    }

    public void clickTrackOrder() {
        trackOrderButton.click();
    }
}
