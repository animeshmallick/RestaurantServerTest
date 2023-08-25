package com.example.restaurantservertest.Customer;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class BookingConfirmation extends Page {
    private final WebDriver driver;

    @FindBy(xpath = "//h1[text()='Booking Confirmed !!']")
    private WebElement bookingConfirmationHeader;
    @FindBy(xpath = "//*[contains(@href,'/Customer/customerLogin.jsp')]")
    private WebElement loginBtn;

    public BookingConfirmation(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains("Booking Confirmation")) {
            throw new InvalidPageException(driver.getCurrentUrl());
        }
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(bookingConfirmationHeader.isDisplayed(),
                "Booking Confirmation header is not displayed");
        Assert.assertTrue(loginBtn.isDisplayed(), "Login button is not displayed");
    }

    public CustomerLogin goToCustomerLogin() throws InvalidPageException {
        loginBtn.click();
        return new CustomerLogin(driver);
    }
}
