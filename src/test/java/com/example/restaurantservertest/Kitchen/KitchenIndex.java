package com.example.restaurantservertest.Kitchen;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class KitchenIndex extends Page {
    private WebDriver driver;
    private final String expectedTitle = "Kitchen Homepage";

    @FindBy(xpath = "//a[@href='/RestaurantServer/Kitchen/KitchenOrders']")
    private WebElement viewOrdersBtn;

    public KitchenIndex(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(viewOrdersBtn.isDisplayed(), "View Orders button is not displayed");
    }

    public KitchenOrders goToOrdersPage() throws InvalidPageException {
        viewOrdersBtn.click();
        return new KitchenOrders(driver);
    }
}
