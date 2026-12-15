package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;
import utils.TestConfig;

public class TestListeners implements ITestListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        if (extent == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ResultsReport.html");
            sparkReporter.config().setReportName("LaraGym Team 3 — Unified E2E Automation Report");
            sparkReporter.config().setDocumentTitle("LaraGym E2E Test Results");
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Project", "LaraGym (DEPI Team 3 - SHR5_SWD6_S1)");
            extent.setSystemInfo("Admin URL", TestConfig.ADMIN_URL);
            extent.setSystemInfo("Member URL", TestConfig.MEMBER_URL);
            extent.setSystemInfo("Browser", TestConfig.BROWSER);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String className = result.getTestClass().getRealClass().getSimpleName();
        String methodName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        System.out.println("[START] " + className + "." + methodName);
        ExtentTest extentTest = (description != null && !description.isBlank())
                ? extent.createTest(className + " :: " + methodName, description)
                : extent.createTest(className + " :: " + methodName);
        TEST.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[PASS]  " + result.getTestClass().getRealClass().getSimpleName()
                + "." + result.getMethod().getMethodName());
        TEST.get().log(Status.PASS, "Test Passed Successfully!");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[FAIL]  " + result.getTestClass().getRealClass().getSimpleName()
                + "." + result.getMethod().getMethodName()
                + " -> " + (result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error"));
        ExtentTest extentTest = TEST.get();
        extentTest.log(Status.FAIL, result.getThrowable());

        String base64 = null;
        Object stored = result.getAttribute("failureScreenshot");
        if (stored instanceof String s && !s.isBlank()) {
            base64 = s;
        } else {
            Object instance = result.getInstance();
            if (instance instanceof BaseTest baseTest) {
                WebDriver driver = baseTest.getDriver();
                if (driver instanceof TakesScreenshot screenshotDriver) {
                    try {
                        base64 = screenshotDriver.getScreenshotAs(OutputType.BASE64);
                    } catch (Exception ignored) {
                    }
                }
            }
        }
        if (base64 != null) {
            extentTest.fail("Screenshot at Failure",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().log(Status.SKIP, "Test Skipped!");
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }
}
