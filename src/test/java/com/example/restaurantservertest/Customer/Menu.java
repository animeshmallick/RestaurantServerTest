package com.example.restaurantservertest.Customer;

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

import java.util.regex.Pattern;

public class Menu extends Page {
    private final WebDriver driver;
    private final String expectedTitle = "Menu Table";

    @FindBy(id = "menuTable")
    private WebElement menuTable;

    @FindBy(xpath = "//a[@href='/RestaurantServer/Cart']")
    private WebElement goToCartLink;

    public Menu(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle)) {
            throw new InvalidPageException(driver.getCurrentUrl());
        }
        PageFactory.initElements(driver, this);
    }

    public void selectAndSave(String productName, int quantity) {
        int rowFromProductName = getRowFromProductName(productName);
        new Select(getProductDropdown(rowFromProductName))
                .selectByValue(Integer.toString(quantity));
        getSaveButton(rowFromProductName).click();
    }

    private int getRowFromProductName(String pName) {
        return Integer.parseInt(
                driver.findElement(
                        By.xpath(String.format("//td[contains(text(),'%s')]/..", pName)))
                        .getAttribute("id")
                        .substring(3));
    }

    public String getProductID(int row) {
        String productIDxPath = "//td[@id='ProductID%s']";
        return driver.findElement(By.xpath(String.format(productIDxPath, row))).getAttribute("innerHTML");
    }

    private WebElement getProductDropdown(int row) {
        String productDropdownXpath = "//select[@id='ProductQuantityDropdown%s']";
        return driver.findElement(By.xpath(String.format(productDropdownXpath, row)));
    }
    private WebElement getSaveButton(int row) {
        String saveButtonXpath = "//button[@id='SaveButton%s']";
        return driver.findElement(By.xpath(String.format(saveButtonXpath, row)));
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(menuTable.isDisplayed(),
                "Menu table is not displayed");
        Assert.assertFalse(driver.findElements(By.xpath(
                "//select[contains(@id,'ProductQuantityDropdown')]")).isEmpty(),
                "Select Quantity dropdown is not displayed.");
        Assert.assertFalse(driver.findElements(By.xpath(
                "//button[contains(@id,'Save')]")).isEmpty(),
                "Save button is not displayed on menu table.");
        Assert.assertTrue(goToCartLink.isDisplayed(),
                "Go To Cart Link is not displayed on Menu.");
    }

    public void validateCookie(String cookieName, String expectedValue) {
        String cookieValue = getCookieValue(cookieName);
        Assert.assertTrue(Pattern.compile(expectedValue).matcher(cookieValue).matches(),
                "Cart cookie value id not as expected");
    }

    public Cart goToCart() throws InvalidPageException {
        goToCartLink.click();
        return new Cart(driver);
    }
}
