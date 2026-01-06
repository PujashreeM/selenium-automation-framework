package com.demo.tests;

import com.demo.utils.ConfigReader;

public class TestConfig {
    public static void main(String[] args) {
        System.out.println("URL: " + ConfigReader.get("url"));
        System.out.println("Browser: " + ConfigReader.get("browser"));
        System.out.println("Username: " + ConfigReader.get("username"));
    }
}
