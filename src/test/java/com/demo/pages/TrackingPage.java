package com.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrackingPage {
    WebDriver driver;

    // Locators
    @FindBy(xpath = "//h1[contains(text(),'Tracking Details')]")
    WebElement trackingHeader;

    @FindBy(id = "orderStatus")
    WebElement orderStatus;

    @FindBy(id = "estimatedDelivery")
    WebElement estimatedDelivery;

    // Constructor
    public TrackingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public boolean isTrackingHeaderDisplayed() {
        return trackingHeader.isDisplayed();
    }

    public String getOrderStatus() {
        return orderStatus.getText();
    }

    public String getEstimatedDelivery() {
        return estimatedDelivery.getText();
    }
}
