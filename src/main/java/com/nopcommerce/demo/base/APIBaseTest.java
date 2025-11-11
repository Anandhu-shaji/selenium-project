package com.nopcommerce.demo.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class APIBaseTest {
    protected static ExtentReports extent;
    protected static final Logger logger = LogManager.getLogger(APIBaseTest.class);

    @BeforeSuite
    public void setupReport() {
        String reportPath = System.getProperty("user.dir") + "/reports/api-test-report.html";
        logger.info("Setting up ExtentReports with report path: {}", reportPath);
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        logger.debug("ExtentSparkReporter initialized for path: {}", reportPath);
        extent = new ExtentReports();
        extent.attachReporter(spark);
        logger.info("ExtentSparkReporter attached to ExtentReports.");
    }

    @AfterSuite
    public void tearDownReport() {
        extent.flush();
    }
}
