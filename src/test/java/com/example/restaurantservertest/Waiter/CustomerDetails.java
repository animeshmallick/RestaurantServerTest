package com.example.restaurantservertest.Waiter;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class CustomerDetails extends Page {
    private final WebDriver driver;
    private final String expectedTitle = "Customer Details";

    @FindBy(name = "tableAllotment")
    private WebElement tableAllotment;

    @FindBy(name = "name")
    private WebElement nameTextBox;

    @FindBy(name = "phone")
    private WebElement phoneTextBox;

    @FindBy(name = "guest")
    private WebElement guestTextBox;

    @FindBy(name = "comment")
    private WebElement commentTextBox;

    @FindBy(name = "tableID")
    private WebElement tableIdTextBox;

    @FindBy(name = "bookingTime")
    private WebElement bookingTimeTextBox;

    @FindBy(name = "customerID")
    private WebElement customerIdTextBox;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement submitBtn;

    public CustomerDetails(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(tableAllotment.isDisplayed(),
                "Table Allotment form is not displayed");

        Assert.assertTrue(nameTextBox.isDisplayed()
                        && nameTextBox.getAttribute("readonly").equals("true"),
                "Name TextBox in the Table Allotment is not as expected");

        Assert.assertTrue(phoneTextBox.isDisplayed()
                        && phoneTextBox.getAttribute("readonly").equals("true"),
                "Comment TextBox in the table allotment is not as expected");

        Assert.assertTrue(guestTextBox.isDisplayed()
                        && guestTextBox.getAttribute("readonly").equals("true"),
                "Guest TextBox in the table allotment is not as expected");

        Assert.assertTrue(commentTextBox.isDisplayed()
                        && commentTextBox.getAttribute("readonly").equals("true"),
                "Comment TextBox in the table allotment is not as expected");

        Assert.assertTrue(tableIdTextBox.isDisplayed()
                        && tableIdTextBox.getAttribute("readonly").equals("true"),
                "Comment TextBox in the table allotment is not as expected");

        Assert.assertTrue(bookingTimeTextBox.isDisplayed()
                        && bookingTimeTextBox.getAttribute("readonly").equals("true"),
                "Comment TextBox in the table allotment is not as expected");

        Assert.assertTrue(customerIdTextBox.isDisplayed()
                        && customerIdTextBox.getAttribute("readonly").equals("true"),
                "Comment TextBox in the table allotment is not as expected");

        Assert.assertTrue(driver.findElement(By.name("tableNumber")).isDisplayed(),
                "Comment TextBox in the table allotment is not as expected");

        Assert.assertTrue(submitBtn.isDisplayed(), "Submit button is not displayed");
    }

    public void validatePageData(String customerName, long phoneNumber, int guest, String comment) {
        Assert.assertTrue(nameTextBox.getAttribute("value").contains(customerName),
                "Customer name mismatch");
        Assert.assertTrue(phoneTextBox.getAttribute("value").contains(Long.toString(phoneNumber)),
                "Phone number mismatch");
        Assert.assertTrue(guestTextBox.getAttribute("value").contains(Integer.toString(guest)),
                "Guest mismatch");
        Assert.assertTrue(commentTextBox.getAttribute("value").contains(comment),
                "Comment mismatch");
        Assert.assertNotNull(tableIdTextBox.getAttribute("value"),"Table ID found null");
        Assert.assertNotNull(bookingTimeTextBox.getAttribute("value"),
                "Booking time cannot be null");
        Assert.assertTrue(customerIdTextBox.getAttribute("value").contains(Long.toString(phoneNumber)),
                "CustomerID mismatch");
    }

    public void setTableNumber(int tableNumber) {
        new Select(driver.findElement(By.name("tableNumber")))
                .selectByValue(Integer.toString(tableNumber));
    }
    public SuccessfulEntry clickSubmitBtn() throws InvalidPageException {
        submitBtn.click();
        return new SuccessfulEntry(driver);
    }
}
