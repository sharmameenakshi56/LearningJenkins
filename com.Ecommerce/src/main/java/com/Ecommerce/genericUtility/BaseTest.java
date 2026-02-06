package com.Ecommerce.genericUtility;

import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest implements IAutoConstant {

	
	public FileUtility f = new FileUtility();
	//public static WebDriver driver;
	public WebDriverUtility w = new WebDriverUtility();
	public ExcelUtilty e = new ExcelUtilty();
	public Logger log =  LogManager.getLogger(BaseTest.class);
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public static WebDriver getDriver() {
		return driver.get();
		
	}
	
	public static void setDriver(WebDriver driverRef) {
		driver.set(driverRef);
	}	
	

	@BeforeSuite(alwaysRun = true)
	public void connectingServer() {
		log.info("server connected successfully");
		ExtentTestManager.createSuite("Ecommerce Automation");
		ExtentTestManager.getTest().info("Server Connected successfully");
		Reporter.log("server connected successfully", true);
	}

	@BeforeTest(alwaysRun = true)
	public void connectingDatabase() {
		log.info("database connected successfully");
		Reporter.log("database connected successfully", true);
	}

	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void setUp(@Optional("chrome") String browser) {
		//String browser = f.readProperty(PROP_PATH, "browser");
		String url = f.readProperty(PROP_PATH, "url");
		WebDriver localDriver = null;
		
		switch (browser) {
		case "chrome":
			localDriver = new ChromeDriver();
			break;
		case "firefox":
			localDriver = new FirefoxDriver();
			break;
		case "edge":
			localDriver = new EdgeDriver();
			break;

		default:
			Reporter.log("Invalid Browser : ", true);
			break;
		}
		log.info(browser + " browser launched Successfully✔");
		Reporter.log(browser + " browser launched Successfully✔", true);
		
		setDriver(localDriver);
		w.maximiseWindow(getDriver());
		w.implicitWait(getDriver(), TIME_SET);
		w.lauchApplication(getDriver(), url);
		log.info("Application launched successfully✔");

	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		log.info("browser closed successfully");
		Reporter.log("browser closed successfully", true);
		getDriver().quit();
		driver.remove();
	}

	@AfterTest(alwaysRun = true)
	public void closeDatabase() {
		log.info("Database closed successfully");
		Reporter.log("Database closed successfully", true);
	}

	@AfterSuite(alwaysRun = true)
	public void closeServer() {
		log.info("Server closed successfully");
		
		ExtentTestManager.flush();
		Reporter.log("Server closed successfully", true);
	}
	
	@BeforeMethod(alwaysRun = true)
	public void beforeMethod(Method method) {
		
		String testName = method.getName();
		ThreadContext.put("testName", testName);
		
		ExtentTestManager.createTest(testName);
		log.info("====== Test Started : " + testName + "==========");
		
	}

}
