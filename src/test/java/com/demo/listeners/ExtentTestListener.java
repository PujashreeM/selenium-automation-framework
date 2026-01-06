package com.demo.listeners;

import com.aventstack.extentreports.*;
import com.demo.base.BaseTest;
import com.demo.utils.ExtentReportManager;
import com.demo.utils.Utility;
import org.openqa.selenium.WebDriver;
import org.testng.*;

public class ExtentTestListener implements ITestListener {

    private static ExtentReports extent = ExtentReportManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return test.get();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest t = extent.createTest(result.getMethod().getMethodName());
        test.set(t);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            Object obj = result.getInstance();
            WebDriver driver = ((BaseTest) obj).getDriver();

            String path = Utility.takeScreenshot(driver, result.getName());
            test.get().addScreenCaptureFromPath(path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
