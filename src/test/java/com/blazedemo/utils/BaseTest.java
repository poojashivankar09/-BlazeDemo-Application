package com.blazedemo.utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.io.FileUtils;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;

	@BeforeSuite
	public void setupReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("test-output/BlazeDemoExtentReport.html");
		spark.config().setDocumentTitle("BlazeDemo Automation Report");
		spark.config().setReportName("BlazeDemo Test Suite");
		spark.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.STANDARD);

		extent = new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("Tester", "Pooja");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Browser", "Chrome");
	}
	@BeforeMethod
	public void setup() {

	    WebDriverManager.chromedriver().setup();   // ⭐ VERY IMPORTANT

	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://blazedemo.com");
	}

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		// Log test status to Extent
		if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
			test.addScreenCaptureFromPath(takeScreenshot(result.getName()));
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "Test Passed");
		} else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
		}

		driver.quit();
	}

	@AfterSuite
	public void tearDownReport() {
		extent.flush();
	}

	// Method to capture screenshot
	public String takeScreenshot(String testName) throws IOException {
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String dest = "test-output/screenshots/" + testName + ".png";
		File target = new File(dest);
		FileUtils.copyFile(src, target);
		return dest;
	}
}