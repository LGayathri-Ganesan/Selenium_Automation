package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.MediaEntityBuilder;

import base.BaseTest;
import utilities.ExtentReportClass;
import utilities.ScreenshotUtil;

import org.openqa.selenium.WebDriver;

import static utilities.EmailUtil.sendEmailWithReport;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentReportClass.reportSetUp();
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return testThread.get();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String[] groups = result.getMethod().getGroups();
        String testName = result.getMethod().getConstructorOrMethod()
                .getMethod().getAnnotation(Test.class).testName();

        if (testName == null || testName.trim().isEmpty()) {
            testName = result.getMethod().getMethodName();
        }

        String groupPrefix = (groups.length > 0) ? "[" + groups[0] + "] " : "";
        String finalTitle = groupPrefix + testName;

        ExtentTest test = extent.createTest(finalTitle);
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        WebDriver driver = BaseTest.getDriver();
        ExtentTest test = testThread.get();
        test.log(Status.PASS, "Test passed: " + result.getMethod().getMethodName());

        try {
            String screenshotPath = ScreenshotUtil.takeScreenshot(driver, result.getMethod().getMethodName());
            test.pass("Screenshot:",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        } catch (Exception e) {
            test.warning("Could not attach screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = BaseTest.getDriver();
        ExtentTest test = testThread.get();
        test.log(Status.FAIL, "Test failed: " + result.getMethod().getMethodName());
        test.log(Status.FAIL, result.getThrowable());

        try {
            String screenshotPath = ScreenshotUtil.takeScreenshot(driver, result.getMethod().getMethodName() + "_fail");
            test.fail("Screenshot:",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        } catch (Exception e) {
            test.warning("Could not attach failure screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = testThread.get();
        if (test != null) {
            test.log(Status.SKIP, "Test skipped: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onStart(ITestContext context) {
        // No changes needed here
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        try {
            sendEmailWithReport();
        } catch (Exception e) {
            throw new RuntimeException("Failed to send email: " + e.getMessage(), e);
        }
    }
}