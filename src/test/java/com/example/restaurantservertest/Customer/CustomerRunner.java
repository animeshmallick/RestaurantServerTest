package com.example.restaurantservertest.Customer;

import com.example.restaurantservertest.Exception.InvalidPageException;
import com.example.restaurantservertest.Page;
import lombok.NonNull;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CustomerRunner <T extends CustomerRunner> {
    private WebDriver driver;
    private Page page;

    public CustomerRunner(@NonNull WebDriver driver) {
        this.driver = driver;
    }
    public T openCustomerIndexPage() {
        CustomerIndex indexPage = null;
        try { indexPage = new CustomerIndex(driver); }
        catch( InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = indexPage;
        indexPage.validatePage();
        return (T) this;
    }
    public T goToCustomerBookingPage() {
        CustomerBooking bookingPage = null;
        try { bookingPage = ((CustomerIndex)page).goToCustomerBooking(); }
        catch(InvalidPageException ex){ Assert.fail(ex.getPageURL()); }
        page = bookingPage;
        bookingPage.validatePage();
        return (T) this;
    }
    public T setCustomerDetails(String name, long phoneNumber, int guest, String comment) {
        CustomerBooking bookingPage = ((CustomerBooking) page);
        bookingPage.setFullNameTextBox(name);
        bookingPage.setPhoneNumberTextBox(Long.toString(phoneNumber));
        bookingPage.setGuestTextBox(Integer.toString(guest));
        bookingPage.setCommentTextBox(comment);
        return (T) this;
    }
    public T submitBooking() {
        BookingConfirmation bookingConfirmationPage = null;
        try { bookingConfirmationPage = ((CustomerBooking)page).clickSubmitButton(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        bookingConfirmationPage.validatePage();
        page = bookingConfirmationPage;
        return (T) this;
    }
    public T goToCustomerLogin() {
        CustomerLogin customerLoginPage = null;
        try { customerLoginPage = ((BookingConfirmation)page).goToCustomerLogin(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = customerLoginPage;
        customerLoginPage.validatePage();
        return (T) this;
    }
    public T setTableID(int tableID) {
        ((CustomerLogin)page).setTableIDTextBox(Integer.toString(tableID));
        return (T) this;
    }
    public T goToMenuFromCustomerLogin() {
        Menu menuPage = null;
        try { menuPage = ((CustomerLogin)page).clickLoginBtn();}
        catch (InvalidPageException ex){ Assert.fail(ex.getPageURL());}
        page = menuPage;
        menuPage.validatePage();
        return (T) this;
    }
    public T validateTableCookieOnMenuPage(int tableId) {
        ((Menu)page).validateCookie("tableID", Integer.toString(tableId));
        return (T) this;
    }
    public T selectAndSaveProduct(String productName, int quantity) {
        ((Menu)page).selectAndSave(productName,quantity);
        return (T) this;
    }
    public T validateCartCookieOnMenu(String expectedCookieFormat) {
        ((Menu)page).validateCookie("cart", expectedCookieFormat);
        return (T) this;
    }
    public T goToCartPage() {
        Cart cartPage = null;
        try { cartPage = ((Menu)page).goToCart();}
        catch (InvalidPageException ex) {Assert.fail(ex.getPageURL());}
        cartPage.validatePage();
        page = cartPage;
        return (T) this;
    }
    public T validateCartCookieOnCart(String expectedCookieFormat) {
        ((Cart)page).validateCookie("cart",expectedCookieFormat);
        return (T) this;
    }
    public T validateProductOnCart(String productName) {
        Assert.assertTrue(((Cart)page).isProductInCart(productName),
                String.format("Product [%s] not found in cart page.", productName));
        return (T) this;
    }
    public T placeOrder() {
        Orders ordersPage = null;
        try { ordersPage = ((Cart)page).placeOrder(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        ordersPage.validateCookie("cart", "");
        ordersPage.validatePage();
        page = ordersPage;
        return (T) this;
    }
    public T validateOrderStatusOnOrdersPage(String productName, String expectedOrderStatus) {
        Assert.assertEquals(expectedOrderStatus, ((Orders) page).getOrderStatus(productName),
                "Order status is not as expected");
        return (T) this;
    }
    public T refreshPage() {
        driver.navigate().refresh();
        return (T) this;
    }
    public T goToMenuFromOrdersPage() {
        Menu menuPage = null;
        try { menuPage = ((Orders)page).goToMenu(); }
        catch (InvalidPageException ex) { Assert.fail(ex.getPageURL()); }
        page = menuPage;
        return (T) this;
    }
}
