package com.coverfox.DriverConfig;

import java.io.IOException;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

import com.coverfox.Utils.Utility;

public class DriverFactory {
	
	
	static WebDriver driver;
	public static WebDriver initBrowser(String browsername) throws IOException {
		
		
		if(browsername.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			Reporter.log("Setting browser as "+browsername, true);
		}
		else if (browsername.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			Reporter.log("Setting browser as "+browsername, true);
		}
		else if(browsername.equalsIgnoreCase("egde")) {
			driver = new EdgeDriver();
			Reporter.log("Setting browser as "+browsername, true);
		}
		driver.manage().window().maximize();
		driver.get(Utility.readDatafromPropertiesFile("url"));
		return driver;
	}
	
	public static  WebDriver getDriver() {
		return driver;
	}

}
