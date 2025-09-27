package com.crm.vtiger.GenaricLibary;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputFilter.Status;
import java.lang.module.ModuleDescriptor.Exports;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ITestListenerImplementation extends BaseClass implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name=result.getName();
		   TakesScreenshot t=(TakesScreenshot)driver;
		   File src=t.getScreenshotAs(OutputType.FILE);
		   File dest=new File("./Screenshot/"+name+".png");
		   ITestListener.super.onTestFailure(result);
		   try {
			   Files.copy(src, dest);9
		   }
		   catch(IOException e) {
			   e.printStackTrace();
		   }
		   test.log(Status.fail,name+"--->failed");

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		JavaUtilty jutil=new JavaUtilty();
		 String dateAndTime = jutil.getdateAndTime("dd-MM-yyyy hh-mm-ss");
		 ExtentSparkReporter reporter=new ExtentSparkReporter("/ExtentReports/repors"+dateAndTime+".html");
		 reporter.config().setReportName("Vtiger REport");
		 reporter.config().setReportName("Execution document");
		 reporter.config().setTheme(Theme.DARK);	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}
	/*//WebDriver driver;
	ExtentReports repors;
	ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		//ITestListener.super.onTestStart(result);
		String methodname = result.getName();
		test=repor.createTest(methodname);
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		ITestListener.super.onTestSuccess(result);
		
	}
	@Override
	public void onTestFaiure (ITestResult result) {
	   String name=result.getName();
	   TakesScreenshot t=(TakesScreenshot)driver;
	   File src=t.getScreenshotAs(OutputType.FILE);
	   File dest=new File("./Screenshot/"+name+".png");
	   ITestListener.super.onTestFailure(result);
	   try {
		   Files.copy(src, dest);9
	   }
	   catch(IOException e) {
		   e.printStackTrace();
	   }
	   test.log(Status.fail,name+"--->failed");
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		//ITestListener.super.onTestSkipped(result);
		String name=result.getName();
		test.log(Status.skip,name+"skipped");
	}
	@Override
	public void onTestFailedButWithinSuccessPercentenageTimeout(ITestResult result) {
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}
	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		ITestListener.super.onTestFailedWithTimeout(result);
	}
	
	
	@Override
	public void onStart(ITestContext context) {
		
	}*/


}
