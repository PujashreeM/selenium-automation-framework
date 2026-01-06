package com.demo.tests;


import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTestWithDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"admin", "password123", true},   // valid
                {"user1", "wrongpass", false},    // invalid
                {"", "", false}                   // empty
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, boolean expectedResult) {
        System.out.println("Testing with: " + username + " / " + password);

        boolean actualResult = false;
        if (username.equals("admin") && password.equals("password123")) {
            actualResult = true;
        }

        Assert.assertEquals(actualResult, expectedResult,
                "❌ Login test failed for user: " + username);
    }
}

