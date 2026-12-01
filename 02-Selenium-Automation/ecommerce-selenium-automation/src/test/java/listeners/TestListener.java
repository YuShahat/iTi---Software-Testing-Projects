package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import drivers.DriverFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentReportManager;
import utils.ScreenshotUtil;

/**
 * Writes every test result to the Extent report and attaches a screenshot
 * when a test fails.
 */
public class TestListener implements ITestListener {

    private static final ExtentReports EXTENT = ExtentReportManager.getReportInstance();
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        CURRENT_TEST.set(EXTENT.createTest(result.getMethod().getMethodName(), description));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        CURRENT_TEST.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = CURRENT_TEST.get();
        test.fail(result.getThrowable());
        try {
            String path = ScreenshotUtil.takeScreenshot(DriverFactory.getDriver(), result.getMethod().getMethodName());
            test.addScreenCaptureFromPath(path, "Screenshot at failure");
        } catch (RuntimeException e) {
            test.warning("Could not capture a screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        CURRENT_TEST.get().skip(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        EXTENT.flush();
    }
}
