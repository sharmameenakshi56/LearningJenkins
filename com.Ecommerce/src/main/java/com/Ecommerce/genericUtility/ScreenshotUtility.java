package com.Ecommerce.genericUtility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtility {
	
	public static String takeScreenshot(WebDriver driver, String testName ) {
		
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmSS").format(new Date());
		
		String path = System.getProperty("user.dir")
				+ "/screenshots/"
				+ testName + "_" + timestamp + ".png";
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(path);
		
		try {
			Files.createParentDirs(dest);
			Files.copy(src, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return path;
		
	}

}
