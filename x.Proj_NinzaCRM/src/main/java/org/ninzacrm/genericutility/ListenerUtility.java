package org.ninzacrm.genericutility;

import java.io.File;
import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;



public class ListenerUtility implements ITestListener,ISuiteListener {

	ExtentReports report;
	ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		Reporter.log("onStart", true);

		//Step 1 : Create object for ExtentSparkReeportor class and pass the file path.
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/ReportFileFromLU.html"); 

		//Step 2 : create object for ExtentReports
		report = new ExtentReports();

		//Step 3 : attach spark to report
		report.attachReporter(spark);

		//Step 4 : Create test and store in local variable of return type ExtentTest
		test = report.createTest("Sample Report");

	}
	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("onTestSuccess", true);


		//Step 5 : log message
		test.log(Status.PASS, "test case pass");

	}



	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("onTestFailure", true);

		//create object for ChromeDriver class
//		WebDriver driver = new ChromeDriver();

		//type cast
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		//capturing screen
		File temp = ts.getScreenshotAs(OutputType.FILE);

		//create a destination file
		File dest = new File ("./errorshots/image.png");

		//copy temp into dest
		try {

			FileHandler.copy(temp, dest);

		}catch (IOException e) {
			e.printStackTrace();
		}


	}
	public void onTestSkipped(ITestResult result) {
		Reporter.log("onTestSkipped", true);

		test.log(Status.SKIP, "test case skipped");

	}

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);

		//Step 6 : save the report
		report.flush();
	}


}
