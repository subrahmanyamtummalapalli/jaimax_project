package reusbility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.google.common.io.Files;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseclassup {
	public static WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;
	public Properties pro;
	public static Logger log = Logger.getLogger(baseclassup.class);
	
	@BeforeSuite
	public void beforeSuite() {
//		ExtentManager.setExtent();
//		DOMConfigurator.configure("log4j.xml");
		PropertyConfigurator.configure("C:\\Users\\SPSOFT\\eclipse-workspace\\updatedjaimaxproject\\log4j.properties");
		try {
			pro = new Properties();
			FileInputStream fis = new FileInputStream("C:\\Users\\SPSOFT\\eclipse-workspace\\updatedjaimaxproject\\upconfig.properties");
			pro.load(fis);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		} 
		ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("./updatedjaimaxproject/extent/extentReport.html");

        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get(pro.getProperty("url"));
        driver.manage().window().maximize();
      
        log.info("Browser launched successfully");

		
		
	}
	
	@BeforeMethod
	public  void logResult(ITestResult result) throws InterruptedException
	{
		if(result.getStatus() == ITestResult.SUCCESS)
		{
			test.pass(result.getThrowable().getMessage());
			
		}
		else if(result.getStatus() == ITestResult.SKIP)
		{
			test.skip(result.getThrowable().getMessage());
		}
		else if(result.getStatus() == ITestResult.FAILURE)
		{
			test.fail(result.getThrowable().getMessage());
		}
		Thread.sleep(5000);
		//driver.close();
	}
	
	
	
    public void launchBrowser() throws FileNotFoundException {
		ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("./updatedjaimaxproject/Screenshot/extentReport.html");
 // Change file path if needed
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter); 
     
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get(pro.getProperty("url"));
        driver.manage().window().maximize();
    }
    @AfterSuite
    public void close() {
        if (driver != null) {
           
        }
        extent.flush(); 
    }
	

}
