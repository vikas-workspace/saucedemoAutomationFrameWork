package com.testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager; //Log4j
import org.apache.logging.log4j.Logger; //Log4j




public class BaseClass {
	
	public static WebDriver driver;
	public static Logger logger;
	public Properties prop;
	public ChromeOptions options;
	
	
	@BeforeMethod
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{
		 options = new ChromeOptions();
		 
		// Disable password manager and credentials popUp 
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		prefs.put("credentials_enable_service", false);
		options.setExperimentalOption("prefs", prefs);
	
		
		
		// Loading ConFig properties file
		FileReader file = new FileReader("./src//main//resources//config.properties"); // location or path of file
		prop = new Properties();
		prop.load(file);
		
		
		// we create logger object : this below line , automatically load the log4j file for every class
		logger=LogManager.getLogger(this.getClass());
		
		
		//
		switch (br.toLowerCase()) {
		case "chrome": driver = new ChromeDriver(options);
			break;

		case "edge": driver = new EdgeDriver();
			break;

		case "fireFox": driver = new FirefoxDriver();
			break;

		default: System.out.println("Invalid Browser Name..");
			return;

		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("appURL")); 
	}
	
	
	// To Generate test data by using RandomStringUtils class, this class contains
	// many methods like randomAlphabetic()
	// To generate random Alphabetic words i.e Name, lastName, email etc..
	 public String randomString() 
	 {
	   String generatedString = RandomStringUtils.randomAlphabetic(5);
	   return generatedString;
	 }
	
	// To generate random Numbers i.e Postal code
	 public String randomNumber() 
	 {
		String generatedNumber = RandomStringUtils.randomNumeric(6);
		return generatedNumber;
	 }
	 
	// captured screenshot for failed test cases 
	 public String captureScreen(String tname) throws IOException
	 {
		String timeStamp =new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
			
		TakesScreenshot takesScreenshot= (TakesScreenshot) driver;  
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
			
		String targetFilePath= System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp+".png";
		File targetFile = new File(targetFilePath);
			
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;
	 }
	
	
	@AfterMethod
	public void tearDown() 
	{
	  driver.quit();
	}
        

}
