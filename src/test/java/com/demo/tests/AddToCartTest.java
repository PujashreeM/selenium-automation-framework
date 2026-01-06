package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.EcommercePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void verifyAddToCart() {

        getDriver().get("https://your-demo-ecommerce-site.com");

        EcommercePage page = new EcommercePage(getDriver());

        page.searchProduct("Laptop");
        page.addFirstProductToCart();

        String message = page.getCartSuccessMessage();

        Assert.assertTrue(message.contains("added to cart"),
                "Product should be added successfully");
    }
}
