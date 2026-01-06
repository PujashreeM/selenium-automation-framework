package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.LoginPage;
import com.demo.pages.HomePage;
import com.demo.utils.ExcelUtils;
import com.demo.listeners.ExtentTestListener;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.AssertUtils;

@Listeners(com.demo.listeners.ExtentTestListener.class)
public class LoginTestWithExcel extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws Exception {
        ExcelUtils excel = new ExcelUtils(
                "src/test/resources/testdata/LoginData.xlsx", "Sheet1");
        return excel.getData();
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, String expectedResult) {

        getDriver().get("https://practicetestautomation.com/practice-test-login/");

        LoginPage loginPage = new LoginPage(getDriver());
        boolean result = loginPage.login(username, password);

        if (expectedResult.equalsIgnoreCase("TRUE")) {
            AssertUtils.assertTrue(result, "Login should succeed");
            new HomePage(getDriver()).clickLogout();
        } else {
            AssertUtils.assertFalse(result, "Login should fail");
        }
    }
}
