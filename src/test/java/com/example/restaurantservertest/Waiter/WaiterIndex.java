package com.example.restaurantservertest.Waiter;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class WaiterIndex extends Page {
    private final WebDriver driver;
    private final String expectedTitle = "Waiter HomePage";

    @FindBy(xpath = "//a[contains(@href,'/Waiter/newEntry.jsp')]")
    private WebElement newEntryButton;

    @FindBy(xpath = "//a[contains(@href,'/Waiter/Tables')]")
    private WebElement viewAllTablesBtn;

    public WaiterIndex(@NonNull WebDriver driver) throws InvalidPageException{
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(newEntryButton.isDisplayed(),
                "New Entry Button is not displayed");
        Assert.assertTrue(viewAllTablesBtn.isDisplayed(),
                "View All Tables is not displayed");
    }

    public NewEntry clickNewEntryBtn() throws InvalidPageException {
        newEntryButton.click();
        return new NewEntry(driver);
    }
     public AllTables clickViewAllTables() throws InvalidPageException {
        viewAllTablesBtn.click();
        return new AllTables(driver);
     }
}
