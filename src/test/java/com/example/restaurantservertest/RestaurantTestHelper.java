package com.example.restaurantservertest;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import java.time.Duration;

@Getter
public class RestaurantTestHelper {
    private WebDriver customerWebDriver;
    private WebDriver waiterWebDriver;
    private WebDriver kitchenWebDriver;

    @DataProvider(name = "customerBookingData")
    public Object[][] customerBookingData() {
        return new  Object[][] {{
                "Automation User",
                Long.parseLong("9999999999"),
                9,
                "Comment from Automation User"
        }};
    }
    @DataProvider(name = "INTEGRATION")
    public Object[][] getIntegrationData() {
        return new Object[][] {{
                "IntegAuto User",
                Long.parseLong("8888888888"),
                8,
                "Integration user comment",
                17
        }};
    }

    @BeforeClass
    public void beforeClassSetup() {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        customerWebDriver = new ChromeDriver();
        customerWebDriver.manage().window().maximize();
        customerWebDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        customerWebDriver.get("http://localhost:8080/RestaurantServer");

        waiterWebDriver = new ChromeDriver();
        waiterWebDriver.manage().window().maximize();
        waiterWebDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        waiterWebDriver.get("http://localhost:8080/RestaurantServer/Waiter");

        kitchenWebDriver = new ChromeDriver();
        kitchenWebDriver.manage().window().maximize();
        kitchenWebDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        kitchenWebDriver.get("http://localhost:8080/RestaurantServer/Kitchen");
    }

    @BeforeMethod
    public void beforeMethodSetup() {

    }

    @AfterClass
    public void tearDown() {
        customerWebDriver.quit();
        waiterWebDriver.quit();
        kitchenWebDriver.quit();
    }
}
