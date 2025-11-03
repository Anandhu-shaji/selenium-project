package com.nopcommerce.demo.reporting;

import com.nopcommerce.demo.base.DriverFactory;
import com.nopcommerce.demo.utils.ExcelUtils;
import com.nopcommerce.demo.utils.ScreenshotUtil;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;

public class TestListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        ExtentTestManager.startTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "✅ Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().log(Status.FAIL, "❌ Test Failed: " + result.getThrowable());
        try {
            // Capture screenshot for UI test failures only
            String path = ScreenshotUtil.captureScreenshot(DriverFactory.getDriver(), result.getName());
            ExtentTestManager.getTest().addScreenCaptureFromPath(path);
        } catch (Exception e) {
            ExtentTestManager.getTest().log(Status.WARNING, "Screenshot not available for API test.");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().log(Status.SKIP, "⚠️ Test Skipped: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }
}
