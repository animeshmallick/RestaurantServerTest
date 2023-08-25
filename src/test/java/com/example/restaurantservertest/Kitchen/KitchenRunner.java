package com.example.restaurantservertest.Kitchen;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class KitchenRunner <T extends KitchenRunner> {
    private WebDriver driver;
    private Page page;

    public KitchenRunner(@NonNull WebDriver driver) { this.driver = driver; }

    public T openKitchenHomePage() {
        KitchenIndex kitchenIndexPage = null;
        try { kitchenIndexPage = new KitchenIndex(driver); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = kitchenIndexPage;
        page.validatePage();
        return (T) this;
    }

    public T goToOrdersPage() {
        KitchenOrders kitchenOrdersPage = null;
        try { kitchenOrdersPage = ((KitchenIndex)page).goToOrdersPage(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = kitchenOrdersPage;
        return (T) this;
    }
    public T validateKitchenOrderNextStep(String productName, String expectedKitchenOrderStatus) {
        Assert.assertTrue(((KitchenOrders)page)
                        .getProductStatus(productName)
                        .contains(expectedKitchenOrderStatus),
        "Order status is not as expected.");
        return (T) this;
    }
    public T validateKitchenOrderQuantity(String productName, int expectedQuantity) {
        Assert.assertEquals(((KitchenOrders)page).getProductQuantity(productName), expectedQuantity,
                "Quantity mismatch in kitchen orders");
        return (T) this;
    }
    public T startPreparing(String productName) {
        ((KitchenOrders)page).startPreparing(productName);
        return (T) this;
    }
    public T orderPrepared(String productName) {
        ((KitchenOrders)page).orderPrepared(productName);
        return (T) this;
    }
    public T refreshPage() {
        driver.navigate().refresh();
        return (T) this;
    }
    public T validateKitchenStackClearance(String productName) {
        try { driver.findElement(By.xpath(String.format(
                "//*[contains(text(),'%s')]", productName
                ))).isDisplayed();
                Assert.fail("Kitchen Order stack is not cleared after ordered delivered");
        }
        catch (Exception ex) { }
        return (T) this;
    }
}
