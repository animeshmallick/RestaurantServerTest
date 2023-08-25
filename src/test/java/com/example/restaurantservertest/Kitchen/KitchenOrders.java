package com.example.restaurantservertest.Kitchen;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class KitchenOrders extends Page {
    private WebDriver driver;
    private final String expectedTitle = "Kitchen Orders";

    @FindBy(id = "ordersTable")
    private WebElement ordersTable;

    public KitchenOrders(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(ordersTable.isDisplayed(), "Orders table is not displayed in kitchen orders");
    }

    public void startPreparing(String productName) {
        driver.findElement(By.xpath(String.format(
                "//td[contains(text(),'%s')]/..//a", productName
        ))).click();
    }
    public void orderPrepared(String productName) {
        startPreparing(productName);
    }
    public String getProductStatus(String productName) {
        return driver.findElement(By.xpath(String.format(
                "//td[contains(text(),'%s')]/..//button", productName
        ))).getText();
    }
    public int getProductQuantity(String productName) {
        return Integer.parseInt(driver.findElement(By.xpath(String.format(
                "//td[contains(text(),'%s')]/../td[2]",productName
        ))).getText());
    }
}
