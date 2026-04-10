package com.leadmanager.base;

import com.leadmanager.pages.LoginPage;
import com.leadmanager.utils.DriverFactory;
import com.leadmanager.utils.DriverHolder;
import com.leadmanager.utils.ExtentReportManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        driver = DriverFactory.createDriver();
        DriverHolder.set(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE && driver != null) {
                ExtentReportManager.addScreenshotOnFailure(
                        driver, result.getMethod().getMethodName());
            }
        } finally {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
            DriverHolder.remove();
        }
    }

    protected LoginPage openLoginPage() {
        return new LoginPage(driver).open();
    }
}
