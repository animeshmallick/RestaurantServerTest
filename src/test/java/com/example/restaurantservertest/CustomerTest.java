package com.example.restaurantservertest;

import com.example.restaurantservertest.Customer.*;
import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Kitchen.KitchenRunner;
import com.example.restaurantservertest.Waiter.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerTest extends RestaurantTestHelper {

    @Test(testName = "Book Table", dataProvider = "customerBookingData")
    public void validateCustomerBooking(String name, long phoneNumber, int guest, String comment) {
        CustomerIndex indexPage = null;
        try { indexPage = new CustomerIndex(getCustomerWebDriver()); }
        catch (InvalidPageException ex){ Assert.fail(ex.getPageURL()); }
        indexPage.validatePage();

        CustomerBooking bookingPage = null;
        try { bookingPage = indexPage.goToCustomerBooking(); }
        catch(InvalidPageException ex) {Assert.fail(ex.getPageURL()); }
        bookingPage.validatePage();
        bookingPage.setFullNameTextBox(name);
        bookingPage.setPhoneNumberTextBox(Long.toString(phoneNumber));
        bookingPage.setGuestTextBox(Integer.toString(guest));
        bookingPage.setCommentTextBox(comment);

        BookingConfirmation bookingConfirmationPage = null;
        try { bookingConfirmationPage = bookingPage.clickSubmitButton(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        bookingConfirmationPage.validatePage();
    }

    @Test(testName = "Login")
    public void validateCustomerLogin() {
        String tableID = "707966";
        CustomerIndex indexPage = null;
        try {indexPage = new CustomerIndex(getCustomerWebDriver());}
        catch (InvalidPageException ex) {Assert.fail(ex.getPageURL()); }
        indexPage.validatePage();

        CustomerLogin customerLoginPage = null;
        try { customerLoginPage = indexPage.goToCustomerLogin(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        customerLoginPage.validatePage();
        customerLoginPage.setTableIDTextBox(tableID);

        Menu menuPage = null;
        try { menuPage = customerLoginPage.clickLoginBtn(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        menuPage.validatePage();
        menuPage.validateCookie("tableID",tableID);
    }

    @Test(testName = "INTEGRATION", dataProvider = "INTEGRATION")
    public void validateIntegrationCustomer(String name, long phoneNumber, int guest,
                                            String comment, int tableNumber) {
        String productName1 = "Maggie",productName2 = "Tea",productName3 = "Coffee",productName4 = "Chicken 65";
        int quantity1 = 8, quantity2 = 7, quantity3 = 5, quantity4 = 2;

        CustomerRunner customer = new CustomerRunner(getCustomerWebDriver())
                .openCustomerIndexPage()
                .goToCustomerBookingPage()
                .setCustomerDetails(name, phoneNumber, guest, comment)
                .submitBooking()
                .goToCustomerLogin();

        WaiterRunner waiter = new WaiterRunner(getWaiterWebDriver())
                .goToWaiterIndexPage()
                .goToCustomerLogin()
                .setCustomerPhoneNumber(phoneNumber)
                .checkCustomerEntry()
                .validateCustomerEntry(name, phoneNumber, guest, comment)
                .setCustomerTable(tableNumber)
                .confirmSuccessfulEntry(name, phoneNumber, tableNumber);

        int tableID = ((SuccessfulEntry)waiter.getPage()).getTableID();

        customer.setTableID(tableID)
                .goToMenuFromCustomerLogin()
                .validateTableCookieOnMenuPage(tableID)
                .selectAndSaveProduct(productName1, quantity1)
                .validateCartCookieOnMenu("AND\\dQ\\d")
                .goToCartPage()
                .validateCartCookieOnCart("AND\\dQ\\d")
                .validateProductOnCart(productName1)
                .placeOrder()
                .validateOrderStatusOnOrdersPage(productName1, "placed");

        waiter.goToHomeFromSuccessfulEntryPage()
                .goToAllTablesPage()
                .validateTableStatus(tableNumber)
                .goToTablePage(tableNumber)
                .verifyTableStatus("Waiting to Confirm")
                .verifyOrderStatus(productName1, "placed")
                .verifyOrderQuantity(productName1, quantity1)
                .confirmOrder(productName1)
                .verifyTableStatus("No Action Required")
                .verifyOrderStatus(productName1, "confirmed");

        customer.refreshPage()
                .validateOrderStatusOnOrdersPage(productName1, "confirmed")
                .goToMenuFromOrdersPage()
                .validateTableCookieOnMenuPage(tableID)
                .selectAndSaveProduct(productName2, quantity2)
                .validateCartCookieOnMenu("AND\\dQ\\d")
                .selectAndSaveProduct(productName3, quantity3)
                .validateCartCookieOnMenu("AND\\dQ\\dAND\\dQ\\d")
                .selectAndSaveProduct(productName4, quantity4)
                .validateCartCookieOnMenu("AND\\dQ\\dAND\\dQ\\dAND\\dQ\\d")
                .goToCartPage()
                .validateCartCookieOnCart("AND\\dQ\\dAND\\dQ\\dAND\\dQ\\d")
                .validateProductOnCart(productName2)
                .validateProductOnCart(productName3)
                .validateProductOnCart(productName4)
                .placeOrder()
                .validateOrderStatusOnOrdersPage(productName2, "placed")
                .validateOrderStatusOnOrdersPage(productName3, "placed")
                .validateOrderStatusOnOrdersPage(productName4, "placed");

        waiter.goToHomeFromTablePage()
                .goToAllTablesPage()
                .goToTablePage(tableNumber)
                .verifyTableStatus("Waiting to Confirm")
                .verifyOrderStatus(productName1, "confirmed")
                .verifyOrderQuantity(productName1, quantity1)
                .verifyOrderStatus(productName2, "placed")
                .verifyOrderQuantity(productName2, quantity2)
                .verifyOrderStatus(productName3, "placed")
                .verifyOrderQuantity(productName3, quantity3)
                .verifyOrderStatus(productName4, "placed")
                .verifyOrderQuantity(productName4, quantity4)
                .deleteOrderFromTablePage(productName4)
                .verifyOrderStatus(productName4, "deleted")
                .confirmAllOrdersOnTable()
                .verifyOrderStatus(productName2, "confirmed")
                .verifyOrderStatus(productName3, "confirmed")
                .goToHomeFromTablePage();

        customer.refreshPage()
                .validateOrderStatusOnOrdersPage(productName2, "confirmed")
                .validateOrderStatusOnOrdersPage(productName3, "confirmed")
                .validateOrderStatusOnOrdersPage(productName4, "deleted");

        KitchenRunner kitchen = new KitchenRunner(getKitchenWebDriver())
                .openKitchenHomePage()
                .goToOrdersPage()
                .validateKitchenOrderNextStep(productName1, "Start Preparing")
                .validateKitchenOrderQuantity(productName1, quantity1)
                .startPreparing(productName1)
                .validateKitchenOrderNextStep(productName1,"Order Prepared");

        customer.refreshPage()
                .validateOrderStatusOnOrdersPage(productName1, "preparing");

        waiter.goToAllTablesPage()
                .goToTablePage(tableNumber)
                .verifyTableStatus("No Action Required")
                .verifyOrderStatus(productName1, "preparing");

        kitchen.orderPrepared(productName1);

        customer.refreshPage()
                .validateOrderStatusOnOrdersPage(productName1, "prepared");

        waiter.refreshPage()
                .verifyTableStatus("Waiting to Deliver")
                .verifyOrderStatus(productName1, "prepared")
                .deliverOrder(productName1)
                .verifyOrderStatus(productName1, "delivered");

        customer.refreshPage()
                .validateOrderStatusOnOrdersPage(productName1, "delivered");

        kitchen.refreshPage()
                .validateKitchenStackClearance(productName1)
                .validateKitchenOrderNextStep(productName2, "Start Preparing")
                .validateKitchenOrderQuantity(productName2, quantity2)
                .startPreparing(productName2)
                .validateKitchenOrderNextStep(productName2,"Order Prepared")
                .validateKitchenOrderNextStep(productName3, "Start Preparing")
                .validateKitchenOrderQuantity(productName3, quantity3)
                .startPreparing(productName3)
                .validateKitchenOrderNextStep(productName3,"Order Prepared")
                .orderPrepared(productName2)
                .orderPrepared(productName3);

        customer.refreshPage()
                .validateOrderStatusOnOrdersPage(productName2, "prepared")
                .validateOrderStatusOnOrdersPage(productName3, "prepared");

        waiter.refreshPage()
                .verifyOrderStatus(productName2, "prepared")
                .deliverOrder(productName2)
                .verifyOrderStatus(productName2, "delivered")
                .verifyOrderStatus(productName3, "prepared")
                .deliverOrder(productName3)
                .verifyOrderStatus(productName3, "delivered")
                .verifyOrderStatus(productName4, "deleted")
                .verifyTableStatus("No Action Required");

        customer.refreshPage()
                .validateOrderStatusOnOrdersPage(productName2, "delivered")
                .validateOrderStatusOnOrdersPage(productName3, "delivered");

        kitchen.refreshPage()
                .validateKitchenStackClearance(productName2)
                .validateKitchenStackClearance(productName3);
    }
}
