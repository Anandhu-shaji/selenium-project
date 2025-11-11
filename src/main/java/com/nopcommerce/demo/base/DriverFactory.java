package com.nopcommerce.demo.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final Logger logger = LogManager.getLogger(DriverFactory.class);

    public static WebDriver initDriver(String browser) {
        logger.info("Initializing WebDriver for browser: {}", browser);
        try {
            if (browser.equalsIgnoreCase("chrome")) {
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
                logger.debug("ChromeDriver initialized successfully");
            } else if (browser.equalsIgnoreCase("firefox")) {
                WebDriverManager.firefoxdriver().setup();
                driver.set(new FirefoxDriver());
                logger.debug("FirefoxDriver initialized successfully");
            } else {
                logger.error("Unsupported browser: {}", browser);
                throw new IllegalArgumentException("Browser not supported: " + browser);
            }

            driver.get().manage().window().maximize();
            logger.info("Browser window maximized");
        } catch (Exception e) {
            logger.error("Error initializing WebDriver", e);
        }
        return driver.get();
    }

    public static WebDriver getDriver() {

        return driver.get();
    }


    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            logger.info("WebDriver session ended");
            driver.remove();
        } else {
            logger.warn("WebDriver is not initialized. Nothing to quit.");
        }
    }
}
