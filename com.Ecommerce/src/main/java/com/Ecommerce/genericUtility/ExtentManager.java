package com.Ecommerce.genericUtility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	private static ExtentReports extent;
	
	private static final String REPORT_PATH = 
			System.getProperty("user.dir") 
			       + "/test-output/extentReport.html" ;
	
	public static synchronized ExtentReports  getExtent() {
		
		if (extent == null) {
			
			ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
			spark.config().setReportName("Ecommerce Automation Suite");
			spark.config().setDocumentTitle("Automation Execution");
			
			extent = new ExtentReports();
			extent.attachReporter(spark);
		}
		
		return extent;
		
	}
	
	

}
