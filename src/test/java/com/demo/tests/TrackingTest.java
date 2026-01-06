package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TrackingTest extends BaseTest {

    @Test
    public void loginAndTrackOrder() {

        getDriver().get("https://practicetestautomation.com/practice-test-login/");

        LoginPage loginPage = new LoginPage(getDriver());
        boolean success = loginPage.login("student", "Password123");

        Assert.assertTrue(success, "Login failed");
        System.out.println("🧭 Order tracking placeholder");
    }
}
