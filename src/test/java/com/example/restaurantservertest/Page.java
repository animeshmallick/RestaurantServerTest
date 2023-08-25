package com.example.restaurantservertest;

import lombok.NonNull;
import org.openqa.selenium.WebDriver;

public abstract class Page {
    private WebDriver driver;

    public Page(@NonNull WebDriver driver) {
        this.driver = driver;
    }

    public abstract void validatePage();

    public String getTitle() { return driver.getTitle(); }

    public String getCookieValue(String cookieName) {
        return driver.manage().getCookieNamed(cookieName).getValue();
    }
}
