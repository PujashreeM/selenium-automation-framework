package com.demo.utils;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"student", "Password123", "TRUE"},
                {"admin", "wrongpass", "FALSE"},
                {"test", "pass123", "FALSE"}
        };
    }
}
