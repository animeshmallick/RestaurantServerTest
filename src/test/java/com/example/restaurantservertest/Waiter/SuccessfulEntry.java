package com.example.restaurantservertest.Waiter;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class SuccessfulEntry extends Page {
    private final WebDriver driver;
    private final String expectedTitle = "Successful Entry";

    @FindBy(id = "name")
    private WebElement nameHeader;
    @FindBy(id = "customerID")
    private WebElement customerIdHeader;
    @FindBy(id = "tableID")
    private WebElement tableIDHeader;
    @FindBy(id = "tableNumber")
    private WebElement tableNumberHeader;
    @FindBy(xpath = "//a[@href='/RestaurantServer/Waiter']")
    private WebElement goHomeBtn;

    public SuccessfulEntry(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().equals(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(nameHeader.isDisplayed(), "Name header is not displayed");
        Assert.assertTrue(customerIdHeader.isDisplayed(), "Customer ID Header is not displayed");
        Assert.assertTrue(tableIDHeader.isDisplayed(), "Table ID Header is not displayed");
        Assert.assertTrue(tableIDHeader.isDisplayed(), "Table Number Header is not displayed");
        Assert.assertTrue(goHomeBtn.isDisplayed(), "Go Home button is not displayed");
    }

    public void validateData(String name, long phone, int tableNumber) {
        Assert.assertTrue(nameHeader.getText().contains(name), "Name not as expected");
        Assert.assertTrue(customerIdHeader.getText().contains(Long.toString(phone)),
                "Phone Number mismatch.");
        Assert.assertTrue(tableNumberHeader.getText().contains(Integer.toString(tableNumber)),
                "Table Number mismatch");
    }

    public int getTableID() {return Integer.parseInt(tableIDHeader.getText().substring(11));}

    public WaiterIndex clickGoHome() throws InvalidPageException {
        goHomeBtn.click();
        return new WaiterIndex(driver);
    }
}
