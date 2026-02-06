package com.Ecommerce.genericUtility;

import org.apache.logging.log4j.ThreadContext;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomListener implements ITestListener  {
	
	@Override
	public void onTestSuccess(ITestResult result) {
		
		ExtentTestManager.getTest().pass("Test Passed");
		
		ThreadContext.clearAll();
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		String path = 
				ScreenshotUtility.takeScreenshot(BaseTest.getDriver(), 
						result.getMethod().getMethodName());
		
		ExtentTestManager.getTest()
						 .fail(result.getThrowable())
						 .addScreenCaptureFromPath(path);
		
		ThreadContext.clearAll();
	}
	
	@Override
	public void onFinish(ITestContext context) {
		ExtentTestManager.flush();
	}
	
	

}
