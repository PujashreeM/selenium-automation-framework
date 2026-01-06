package com.demo.tests;

import com.demo.base.BaseTest;
import org.testng.annotations.Test;

public class DemoDuckDuckGoTest extends BaseTest {

    @Test
    public void openDuckDuckGo() {
        getDriver().get("https://duckduckgo.com");
        System.out.println("Title from DuckDuckGoTest: " + getDriver().getTitle());
    }
}
