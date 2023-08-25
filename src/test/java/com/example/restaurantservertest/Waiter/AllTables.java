package com.example.restaurantservertest.Waiter;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class AllTables extends Page {
    private WebDriver driver;
    private final String expectedTitle = "Table Views";

    @FindBy(id = "tablesTable")
    private WebElement tables;

    public AllTables(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    private WebElement getTableLink(int tableNumber) {
        By tableIdentifier = By.xpath(String.format(
                "//a[@href='/RestaurantServer/Waiter/Table?tableNumber=%s']", tableNumber));
        return driver.findElement(tableIdentifier);
    }

    public String getTableStatus(int tableNumber) {
        By tableStatusIdentifier = By.xpath(String.format(
                "//a[@href='/RestaurantServer/Waiter/Table?tableNumber=%s']/../../td[2]", tableNumber
        ));
        return driver.findElement(tableStatusIdentifier).getText();
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(tables.isDisplayed(), "All tables table is not displayed");
    }

    public Table goToTable(int tableNumber) throws InvalidPageException {
        getTableLink(tableNumber).click();
        return new Table(driver);
    }
}
