package utilities;

import com.aventstack.extentreports.Status;
import com.demo.listeners.ExtentTestListener;
import org.testng.Assert;

public class AssertUtils {

    private static void log(Status status, String message) {
        if (ExtentTestListener.getTest() != null) {
            ExtentTestListener.getTest().log(status, message);
        }
    }

    public static void assertEquals(String actual, String expected, String message) {
        try {
            Assert.assertEquals(actual, expected);
            log(Status.PASS, "PASS: " + message + " | Expected: " + expected + " | Actual: " + actual);
        } catch (AssertionError e) {
            log(Status.FAIL, "FAIL: " + message + " | Expected: " + expected + " | Actual: " + actual);
            throw e;
        }
    }

    public static void assertTrue(boolean condition, String message) {
        try {
            Assert.assertTrue(condition);
            log(Status.PASS, "PASS: " + message);
        } catch (AssertionError e) {
            log(Status.FAIL, "FAIL: " + message);
            throw e;
        }
    }

    public static void assertFalse(boolean condition, String message) {
        try {
            Assert.assertFalse(condition);
            log(Status.PASS, "PASS: " + message);
        } catch (AssertionError e) {
            log(Status.FAIL, "FAIL: " + message);
            throw e;
        }
    }
}
