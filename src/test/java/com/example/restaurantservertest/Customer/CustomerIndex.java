package com.example.restaurantservertest.Customer;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.Getter;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

@Getter
public class CustomerIndex extends Page {
    @FindBy(id = "book")
    private WebElement bookingLink;
    @FindBy(id = "login")
    private WebElement loginLink;

    private final WebDriver driver;
    private final String expectedTitle = "Welcome To Restaurant";

    public CustomerIndex(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle)) {
            throw new InvalidPageException(driver.getCurrentUrl());
        }
        PageFactory.initElements(driver, this);
    }

    public CustomerBooking goToCustomerBooking() throws InvalidPageException {
        bookingLink.click();
        return new CustomerBooking(driver);
    }

    public CustomerLogin goToCustomerLogin() throws InvalidPageException {
        loginLink.click();
        return new CustomerLogin(driver);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(bookingLink.isDisplayed(),
                "Book Table button is not displayed.");
        Assert.assertTrue(loginLink.isDisplayed(),
                "Login button is not displayed.");
    }
}
