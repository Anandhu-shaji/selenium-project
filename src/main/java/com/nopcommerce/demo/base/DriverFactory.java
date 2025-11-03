package com.nopcommerce.demo.base;

import org.openqa.selenium.WebDriver;

public class DriverFactory {
    private static WebDriver driver;
    public static WebDriver getDriver() {
        return driver;
    }

    public static void initDriver() {
    }

    public static void quitDriver() {
    }
}
