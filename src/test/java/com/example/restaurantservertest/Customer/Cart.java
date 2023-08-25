package com.example.restaurantservertest.Customer;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.regex.Pattern;

public class Cart extends Page {
    @FindBy(id = "Row0")
    private WebElement cartTableTopRow;

    @FindBy(xpath = "//input[@value='Place order']")
    private WebElement placeOrderBtn;

    @FindBy(xpath = "//a[@href='/RestaurantServer/Orders']")
    private WebElement goToOrdersLink;

    private WebDriver driver;
    private final String expectedTitle = "My Cart";

    public Cart(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle)) {
            throw new InvalidPageException(driver.getCurrentUrl());
        }
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(cartTableTopRow.isDisplayed(), "Cart Table is not displayed");
        Assert.assertTrue(placeOrderBtn.isDisplayed(), "Place Order button is not displayed");
        Assert.assertTrue(goToOrdersLink.isDisplayed(), "Go To Your Orders link is not displayed");
    }

    public void validateCookie(String cookieName, String expectedValue) {
        Assert.assertTrue(Pattern.compile(expectedValue).matcher(getCookieValue(cookieName)).matches(),
                "Cookie value is not as expected in cart page");
    }

    public Orders placeOrder() throws InvalidPageException{
        placeOrderBtn.click();
        return new Orders(driver);
    }

    public Orders clickYourOrdersBtn() throws InvalidPageException {
        goToOrdersLink.click();
        return new Orders(driver);
    }
    public boolean isProductInCart(String productName) {
        return driver.findElement(By.xpath(
                String.format("//td[contains(text(),'%s')]", productName)
        )).isDisplayed();
    }
}
