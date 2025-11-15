package com.testng.demo;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import com.testng.Utils.DriverUtils;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)

    public void setup() {
        DriverUtils.createDriver("chrome");
        driver = DriverUtils.getDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        DriverUtils.quitDriver();
    }

    @AfterSuite
    public void tearDownSuite() {
    if (driver != null) {
        driver.quit();
    }
    EmailReportSender.sendReport("recipient@example.com");
}

}
