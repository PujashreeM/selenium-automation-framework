package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.HomePage;
import com.demo.pages.LoginPage;
import com.demo.listeners.ExtentTestListener;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.AssertUtils;

@Listeners(com.demo.listeners.ExtentTestListener.class)
public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"student", "Password123", true},
                {"wrongUser", "Password123", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, boolean expectedSuccess) {

        getDriver().get("https://practicetestautomation.com/practice-test-login/");

        LoginPage loginPage = new LoginPage(getDriver());
        boolean result = loginPage.login(username, password);

        if (expectedSuccess) {
            AssertUtils.assertTrue(result, "Login should succeed");
            new HomePage(getDriver()).clickLogout();
        } else {
            AssertUtils.assertFalse(result, "Login should fail");
        }

        getDriver().navigate().refresh();
    }
}
