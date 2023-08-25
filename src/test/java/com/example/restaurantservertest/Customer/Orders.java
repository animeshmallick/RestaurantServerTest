package com.example.restaurantservertest.Customer;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Orders extends Page {
    @FindBy(id = "orders")
    private WebElement yourOrdersTable;

    @FindBy(xpath = "//input[@value='Generate Bill']")
    private WebElement generateBillBtn;

    @FindBy(id = "goToMenu")
    private WebElement goToMenuLink;

    private WebDriver driver;
    private final String expectedTitle = "Your Orders";

    public Orders(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!driver.getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(yourOrdersTable.isDisplayed(), "Your Order table is not displayed.");
        Assert.assertTrue(generateBillBtn.isDisplayed(), "Generate Bill button is not displayed.");
    }

    public void validateCookie(String cookieName, String cookieValue) {
        Assert.assertEquals(driver.manage().getCookieNamed(cookieName).getValue(), cookieValue,
                "Cookie value is not as expected");
    }
    public String getOrderStatus(String productName) {
        return driver.findElement(By.xpath(
                String.format("//td[contains(text(),'%s')]/../td[5]", productName)
        )).getText();
    }
    public Menu goToMenu() throws InvalidPageException {
        goToMenuLink.click();
        return new Menu(driver);
    }
}
