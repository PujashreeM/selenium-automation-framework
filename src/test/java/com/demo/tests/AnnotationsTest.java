package com.demo.tests;

import org.testng.annotations.*;

public class AnnotationsTest {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite - Runs once before all tests in suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test - Runs before <test> in testng.xml");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class - Runs before first method in class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method - Runs before each @Test");
    }

    @Test
    public void test1() {
        System.out.println("Executing Test 1");
    }

    @Test
    public void test2() {
        System.out.println("Executing Test 2");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method - Runs after each @Test");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class - Runs after all methods in class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After Test - Runs after <test> in testng.xml");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite - Runs once after all tests in suite");
    }
}
