package com.leadmanager.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;

import java.io.File;

public class ExtentReportManager {

    private static final Logger log = LoggerFactory.getLogger(ExtentReportManager.class);

    private static final String REPORT_DIR      = System.getProperty("user.dir") + File.separator + "TestReport";
    private static final String REPORT_FILE     = REPORT_DIR + File.separator + "report.html";

    private static ExtentReports extentReports;
    private static ExtentTest extentTest;

    private ExtentReportManager() {}

    public static synchronized ExtentReports initReport() {
        if (extentReports == null) {
            new File(REPORT_DIR).mkdirs();

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_FILE);
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("Lead Manager — UI Test Report");
            sparkReporter.config().setReportName("Lead Manager UI Tests");
            sparkReporter.config().setEncoding("utf-8");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Application", "Lead Manager");
            extentReports.setSystemInfo("Base URL", ConfigLoader.get("base.url"));
            extentReports.setSystemInfo("Browser", "Chrome");
            log.info("Extent report initialised at: {}", REPORT_FILE);
        }
        return extentReports;
    }

    public static synchronized void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
            extentReports = null;
            extentTest = null;
            log.info("Extent report flushed to: {}", REPORT_FILE);
        }
    }

    public static synchronized void startTest(String testName, String description) {
        extentTest = extentReports.createTest(testName, description);
    }

    public static ExtentTest getTest() {
        return extentTest;
    }

    public static synchronized void updateResultInReport(int testngStatus, String comment) {
        Status status = mapStatus(testngStatus);
        comment = (comment == null) ? "" : comment;
        getTest().log(status, comment);
    }

    public static synchronized void addScreenshotOnFailure(WebDriver driver, String testName) {
        String filePath = ScreenshotUtils.captureAndSave(driver, testName);
        if (filePath != null) {
            try {
                getTest().fail("Screenshot on failure",
                        com.aventstack.extentreports.MediaEntityBuilder
                                .createScreenCaptureFromPath(filePath).build());
            } catch (Exception e) {
                log.error("Error attaching screenshot for {}: {}", testName, e.getMessage());
                getTest().log(Status.FAIL, "Screenshot saved at: " + filePath);
            }
        } else {
            getTest().log(Status.FAIL, "Could not capture screenshot for: " + testName);
        }
    }

    private static Status mapStatus(int testngStatus) {
        switch (testngStatus) {
            case ITestResult.SUCCESS: return Status.PASS;
            case ITestResult.FAILURE: return Status.FAIL;
            default:                  return Status.SKIP;
        }
    }
}
