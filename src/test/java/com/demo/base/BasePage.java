package com.demo.base;

import com.aventstack.extentreports.Status;
import com.demo.listeners.ExtentTestListener;
import com.demo.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void click(WebElement element, String name) {
        WaitUtils.waitForClickable(driver, element).click();
        log("Clicked: " + name);
    }

    protected void type(WebElement element, String value, String name) {
        WaitUtils.waitForVisibility(driver, element).clear();
        element.sendKeys(value);
        log("Typed '" + value + "' into: " + name);
    }

    protected boolean waitForUrlContains(String value) {
        return WaitUtils.waitForUrlContains(driver, value);
    }

    protected void log(String message) {
        if (ExtentTestListener.getTest() != null) {
            ExtentTestListener.getTest().log(Status.INFO, message);
        }
        System.out.println("ℹ️ " + message);
    }
}
