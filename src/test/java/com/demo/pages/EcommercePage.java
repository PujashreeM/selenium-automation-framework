package com.demo.pages;

import com.demo.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcommercePage extends BasePage {

    @FindBy(id = "search")
    private WebElement searchBox;

    @FindBy(xpath = "//button[text()='Search']")
    private WebElement searchBtn;

    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private WebElement addToCartBtn;

    @FindBy(css = ".cart-message")
    private WebElement cartMessage;

    public EcommercePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void searchProduct(String product) {
        type(searchBox, product, "Search Box");
        click(searchBtn, "Search Button");
    }

    public void addFirstProductToCart() {
        click(addToCartBtn, "Add To Cart");
    }

    public String getCartSuccessMessage() {
        return cartMessage.getText().trim();
    }
}
