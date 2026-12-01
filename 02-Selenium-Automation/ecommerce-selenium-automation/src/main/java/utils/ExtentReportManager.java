package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * Holds the single ExtentReports instance used for the whole test run.
 */
public final class ExtentReportManager {

    private static ExtentReports extent;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getReportInstance() {
        if (extent == null) {
            String path = System.getProperty("user.dir") + "/reports/ExtentReport.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("E-Commerce Automation Test Results");
            reporter.config().setDocumentTitle("Test Automation Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester", "Youssef Shahat");
            extent.setSystemInfo("Browser", ConfigReader.get("browser", "edge"));
            extent.setSystemInfo("Application", ConfigReader.get("url"));
        }
        return extent;
    }
}
