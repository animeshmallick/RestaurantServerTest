package com.example.restaurantservertest.Customer;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CustomerLogin extends Page {
    @FindBy(name = "tableID")
    private WebElement tableIDTextBox;

    @FindBy(xpath = "//input[@value='Login.']")
    private WebElement loginBtn;

    private final WebDriver driver;
    private final String expectedTitle = "Login";

    public CustomerLogin(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle)) {
            throw new InvalidPageException(driver.getCurrentUrl());
        }
        PageFactory.initElements(driver, this);
    }

    public void setTableIDTextBox(String tableID) {
        tableIDTextBox.sendKeys(tableID);
    }

    public Menu clickLoginBtn() throws InvalidPageException {
        loginBtn.click();
        return new Menu(driver);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(tableIDTextBox.isDisplayed(),
                "TableID textbox is not displayed in customer login form");
        Assert.assertTrue(loginBtn.isDisplayed(),
                "Login Button is not displayed in customer login form");
    }
}
