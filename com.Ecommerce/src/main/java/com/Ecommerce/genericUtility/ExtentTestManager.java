package com.Ecommerce.genericUtility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {
	
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static ExtentReports extent;
	
	public static synchronized void createSuite(String suiteName) {
		
		extent = ExtentManager.getExtent();
		
		ExtentTest suiteNode = 
				extent.createTest(suiteName + " - Suite Setup");
		
		test.set(suiteNode);
	}
	
	public static synchronized void createTest(String testName) {
		
		if(extent == null) {
			extent = ExtentManager.getExtent();
		}
		
		ExtentTest extentTest = 
				extent.createTest(testName);
		
		test.set(extentTest);
				
	}
	
	public static ExtentTest getTest() {
		return test.get();
	}
	
	public static synchronized void flush() {
		if(extent != null)
			extent.flush();
	}

}
