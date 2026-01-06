package com.demo.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstSeleniumTest {
    public static void main(String[] args) {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Print Title
        System.out.println("Page Title is: " + driver.getTitle());

//        Navigate to YouTube
        driver.navigate().to("https://www.youtube.com");
        // Print YouTube Title
        System.out.println("Page Title is: " + driver.getTitle());

        // Navigate back to Google
        driver.navigate().back();
        driver.navigate().refresh();


        // Close Browser
        driver.quit();
    }
}

