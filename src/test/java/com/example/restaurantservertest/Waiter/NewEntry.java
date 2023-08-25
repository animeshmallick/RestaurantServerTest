package com.example.restaurantservertest.Waiter;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class NewEntry extends Page {
    private final WebDriver driver;
    private final String expectedTitle = "New Customer Entry";

    @FindBy(name = "newCustomerEntryForm")
    private WebElement newEntryForm;

    @FindBy(name = "phoneNumber")
    private WebElement phoneNumberTextBox;

    @FindBy(xpath = "//input[@value='Find Customer']")
    private WebElement findCustomerBtn;

    public NewEntry(@NonNull WebDriver driver) throws InvalidPageException{
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(newEntryForm.isDisplayed(),
                "New Entry form is not displayed");
        Assert.assertTrue(phoneNumberTextBox.isDisplayed(),
                "Phone Number text box is not displayed");
        Assert.assertTrue(findCustomerBtn.isDisplayed(),
                "Find Customer button is not displayed");
    }

    public void setPhoneNumber(String phoneNumber) {
        phoneNumberTextBox.sendKeys(phoneNumber);
    }

    public CustomerDetails clickFindCustomer() throws InvalidPageException {
        findCustomerBtn.click();
        return new CustomerDetails(driver);
    }
}
