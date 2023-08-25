package com.example.restaurantservertest.Waiter;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Table extends Page {
    private WebDriver driver;
    private final String expectedTitle = "Table Details";

    @FindBy(xpath = "//h1[2]")
    private WebElement tableStatus;

    @FindBy(xpath = "//a[contains(@href,'/Waiter/ConfirmAllOrders?')]")
    private WebElement confirmAllOrderBtn;

    @FindBy(id = "goHome")
    private WebElement goHomeBtn;

    public Table(@NonNull WebDriver driver) throws InvalidPageException {
        super(driver);
        this.driver = driver;
        if(!getTitle().contains(expectedTitle))
            throw new InvalidPageException(driver.getCurrentUrl());
        PageFactory.initElements(driver, this);
    }

    @Override
    public void validatePage() {
        Assert.assertTrue(tableStatus.isDisplayed(), "Table Status is not displayed");
    }
    public void confirmOrder(String productName) {
        driver.findElement(By.xpath(String.format(
                "//td[contains(text(),'%s')]/../td[4]/a", productName
        ))).click();
    }
    public void  deleteOrder(String productName) {
        driver.findElement(By.xpath(String.format(
                "//td[contains(text(),'%s')]/../td[5]/a", productName
                ))).click();
    }
    public String getOrderStatus(String productName) {
        return driver.findElement(
                By.xpath(String.format("//td[contains(text(),'%s')]/../td[3]", productName))).getText();
    }
    public int getOrderQuantity(String productName) {
        return Integer.parseInt(driver.findElement(
                By.xpath(String.format("//td[contains(text(),'%s')]/../td[2]", productName))).getText());
    }
    public void clickPlaceAllOrder() {
        confirmAllOrderBtn.click();
    }
    public String getTableStatus() {
        return tableStatus.getText();
    }
    public WaiterIndex goHome() throws InvalidPageException{
        goHomeBtn.click();
        return new WaiterIndex(driver);
    }
    public void deliverOrder(String productName) {
        driver.findElement(By.xpath(String.format(
                "//td[contains(text(),'%s')]/..//a", productName
        ))).click();
    }
}
