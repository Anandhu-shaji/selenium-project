package com.nopcommerce.demo.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ExtentManager {
    public static ExtentReports extent;
    private static final Logger logger = LogManager.getLogger(ExtentManager.class);
    public static String path;

    public static ExtentReports createInstance() {
        if (extent == null) {
            path = "reports/extent-report.html";
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(path);
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("Automation Test Report");
            sparkReporter.config().setReportName("UI + API Test Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Framework", "Selenium + REST Assured");
            extent.setSystemInfo("Author", "Your Name");
            logger.info("ExtentReports initialized at {}", "reports/extent-report.html");
        }
        return extent;
    }

    public static ExtentReports getInstance() {
        if (extent == null)
            createInstance();
        logger.info("Create ExtentReports instance");
        return extent;
    }

    public static void flush() {
        if (extent != null)
            extent.flush();
        logger.info("ExtentReports flushed successfully");
    }

}
