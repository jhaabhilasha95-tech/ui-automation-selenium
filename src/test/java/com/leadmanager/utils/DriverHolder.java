package com.leadmanager.utils;

import org.openqa.selenium.WebDriver;

public class DriverHolder {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverHolder() {}

    public static void set(WebDriver driver) {
        DRIVER.set(driver);
    }

    public static WebDriver get() {
        return DRIVER.get();
    }

    public static void remove() {
        DRIVER.remove();
    }
}
