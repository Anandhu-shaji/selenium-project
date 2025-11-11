package com.nopcommerce.demo.base;

import com.aventstack.extentreports.ExtentReports;
import com.nopcommerce.demo.reporting.ExtentManager;
import com.nopcommerce.demo.utils.ConfigReader;
import com.nopcommerce.demo.utils.EmailUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;


public class BaseTest {
    protected WebDriver driver;
    private ConfigReader configReader;
    private static final Logger logger = LogManager.getLogger(BaseTest.class);
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        configReader = new ConfigReader();
        logger.info("Initializing WebDriver");
        driver = DriverFactory.initDriver(configReader.getProperty("browser"));
        logger.info("WebDriver initialized successfully");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(configReader.getProperty("url"));


    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
        logger.info("WebDriver closed successfully");
    }

    @AfterSuite
    public void sendTestReport() {

        ExtentManager.extent.flush();
        String reportPath = ExtentManager.path;
        EmailUtil.sendEmailWithAttachment(reportPath);
    }
}
