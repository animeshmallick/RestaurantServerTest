package com.example.restaurantservertest.Waiter;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.Getter;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class WaiterRunner <T extends WaiterRunner> {
    private WebDriver driver;
    @Getter private Page page;
    public WaiterRunner(@NonNull WebDriver driver) {
        this.driver = driver;
    }

    public T goToWaiterIndexPage() {
        WaiterIndex waiterIndexPage = null;
        try { waiterIndexPage = new WaiterIndex(driver); }
        catch( InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = waiterIndexPage;
        waiterIndexPage.validatePage();
        return (T) this;
    }
    public T goToCustomerLogin() {
        NewEntry newEntryPage = null;
        try { newEntryPage = ((WaiterIndex)page).clickNewEntryBtn(); }
        catch(InvalidPageException ex) {Assert.fail(ex.getPageURL());}
        page = newEntryPage;
        newEntryPage.validatePage();
        return (T) this;
    }
    public T setCustomerPhoneNumber(long phoneNumber) {
        ((NewEntry)page).setPhoneNumber(Long.toString(phoneNumber));
        return (T) this;
    }
    public T checkCustomerEntry() {
        CustomerDetails customerDetailsPage = null;
        try {customerDetailsPage = ((NewEntry)page).clickFindCustomer();}
        catch (InvalidPageException ex) {Assert.fail(ex.getPageURL());}
        page = customerDetailsPage;
        customerDetailsPage.validatePage();
        return (T) this;
    }
    public T validateCustomerEntry(String name, long phoneNumber, int guest, String comment) {
        ((CustomerDetails)page).validatePageData(name, phoneNumber, guest, comment);
        return (T) this;
    }
    public T setCustomerTable(int tableNumber) {
        ((CustomerDetails)page).setTableNumber(tableNumber);
        return (T) this;
    }
    public T confirmSuccessfulEntry(String name, long phoneNumber, int tableNumber) {
        SuccessfulEntry successfulEntryPage = null;
        try { successfulEntryPage = ((CustomerDetails)page).clickSubmitBtn();}
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL());}
        page = successfulEntryPage;
        successfulEntryPage.validatePage();
        successfulEntryPage.validateData(name,phoneNumber, tableNumber);
        return (T) this;
    }
    public T goToHomeFromSuccessfulEntryPage() {
        WaiterIndex waiterIndexPage = null;
        try { waiterIndexPage = ((SuccessfulEntry)page).clickGoHome(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = waiterIndexPage;
        return (T) this;
    }
    public T goToAllTablesPage() {
        AllTables waiterAllTables = null;
        try { waiterAllTables = ((WaiterIndex)page).clickViewAllTables(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = waiterAllTables;
        waiterAllTables.validatePage();
        return (T) this;
    }
    public T validateTableStatus(int tableNumber) {
        String tableStatus = ((AllTables)page).getTableStatus(tableNumber);
        Assert.assertEquals(tableStatus, "Waiting to Confirm",
                "Status of table is not as expected.");
        return (T) this;
    }
    public T goToTablePage(int tableNumber) {
        Table tablePage = null;
        try { tablePage = ((AllTables)page).goToTable(tableNumber); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        tablePage.validatePage();
        page = tablePage;
        return (T) this;
    }
    public T verifyTableStatus(String expectedStatus) {
        Assert.assertTrue(((Table)page).getTableStatus().contains(expectedStatus),
                "Table Status is not as expected.");
        return (T) this;
    }
    public T verifyOrderStatus(String productName, String expectedOrderStatus) {
        Assert.assertEquals(((Table)page).getOrderStatus(productName), expectedOrderStatus,
                "Order status is not as expected.");
        return (T) this;
    }
    public T verifyOrderQuantity(String productName, int quantity) {
        Assert.assertEquals(((Table)page).getOrderQuantity(productName), quantity,
                "Order status is not as expected.");
        return (T) this;
    }
    public T confirmOrder(String productName) {
        ((Table)page).confirmOrder(productName);
        return (T) this;
    }
    public T goToHomeFromTablePage() {
        WaiterIndex waiterIndex = null;
        try { waiterIndex = ((Table)page).goHome(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = waiterIndex;
        return (T) this;
    }
    public T deleteOrderFromTablePage(String productName) {
        ((Table)page).deleteOrder(productName);
        return (T) this;
    }
    public T confirmAllOrdersOnTable() {
        ((Table)page).clickPlaceAllOrder();
        return (T) this;
    }
    public T refreshPage() {
        driver.navigate().refresh();
        return (T) this;
    }
    public T deliverOrder(String productName) {
        ((Table)page).deliverOrder(productName);
        return (T) this;
    }
}
