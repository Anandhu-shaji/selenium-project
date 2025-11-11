package com.nopcommerce.demo.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    protected static final Logger logger = LogManager.getLogger(RetryAnalyzer.class);
    private int counter = 0;
    private static final int retryCount = 2;//Number of retries

    @Override
    public boolean retry(ITestResult result) {
        // Get the actual cause of test failure
        if (counter < retryCount) {
            counter++;
            logger.info("🔁 Retrying test '" + result.getName() + "' (attempt " + (counter + 1) + ")");
            return true; // Retry the test
        }
        return false; // Stop retrying
    }

    private boolean isRetryableException(Throwable cause) {
        return cause instanceof StaleElementReferenceException
                || cause instanceof TimeoutException
                || cause instanceof ElementClickInterceptedException
                || cause instanceof WebDriverException
                || cause instanceof NoSuchSessionException; // optional broad catch
    }
}
