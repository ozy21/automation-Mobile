package com.tring.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.tring.drivers.DriverManager;
import com.tring.utils.ExtentManager;
import com.tring.utils.LoggerUtil;
import com.tring.utils.ScreenshotUtil;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger logger = LoggerUtil.getLogger(TestListener.class);
    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        logger.info("Test suite started: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        logger.info("Test suite finished: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest t = extent.createTest(result.getMethod().getMethodName());
        testThread.set(t);
        logger.info("Test started: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test failed: {}", result.getMethod().getMethodName());
        AppiumDriver driver = DriverManager.getDriver();
        if (driver != null) {
            String path = ScreenshotUtil.takeAndReturnPath(driver, result.getMethod().getMethodName());
            if (path != null) {
                try {
                    testThread.get().fail(result.getThrowable()).addScreenCaptureFromPath(path);
                } catch (Exception e) {
                    logger.error("Failed to attach screenshot to report", e);
                }
            }
        } else {
            testThread.get().fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().skip(result.getThrowable());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }
}
