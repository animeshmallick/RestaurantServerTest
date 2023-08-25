package com.example.restaurantservertest.Customer;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CustomerBooking extends Page {
    @FindBy(name = "name")
    private WebElement fullNameTextBox;

    @FindBy(name = "phone")
    private WebElement phoneNumberTextBox;

    @FindBy(name = "guest")
    private WebElement guestTextBox;

    @FindBy(name = "comment")
    private WebElement commentTextBox;

    @FindBy(name = "confirmBooking")
    private WebElement confirmBookingBtn;

    private final WebDriver driver;
    private final String expectedTitle = "Booking Details";

    public CustomerBooking(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle)) {
            throw new InvalidPageException(driver.getCurrentUrl());
        }
        PageFactory.initElements(driver, this);
    }

    public void setFullNameTextBox(String name) {
        fullNameTextBox.sendKeys(name);
    }
    public void setPhoneNumberTextBox(String phoneNumber) {
        phoneNumberTextBox.sendKeys(phoneNumber);
    }
    public void setGuestTextBox(String guest) {
        guestTextBox.sendKeys(guest);
    }
    public void setCommentTextBox(String comment) {
        commentTextBox.sendKeys(comment);
    }

    public BookingConfirmation clickSubmitButton() throws InvalidPageException {
        confirmBookingBtn.click();
        return new BookingConfirmation(driver);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(fullNameTextBox.isDisplayed(),
                "Full name textbox is not displayed in customer booking form");
        Assert.assertTrue(phoneNumberTextBox.isDisplayed(),
                "Phone Number textbox is not displayed in customer booking form");
        Assert.assertTrue(guestTextBox.isDisplayed(),
                "Guests textbox is not displayed in customer booking form");
        Assert.assertTrue(confirmBookingBtn.isDisplayed(),
                "Comments textbox is not displayed in customer booking form");
        Assert.assertTrue(confirmBookingBtn.isDisplayed(),
                "Confirm Booking Button is not displayed in customer booking form");
    }
}
