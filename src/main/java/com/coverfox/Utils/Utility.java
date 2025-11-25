package com.coverfox.Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utility {

	// screenshot
	// wait
	// excel reading
	// scroll into view
	
	public static void getsScreenshot(WebDriver driver , String screenShotName) throws IOException {
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
		String path = System.getProperty("user.dir");
		File dest = new File(path + "\\screenShot\\" + screenShotName + "_" + timestamp + ".png");
		System.out.println("taking screenshot and saving at the location... " + dest);
		FileHandler.copy(src, dest);
	}
	
	public static void scrollIntoView(WebDriver driver, WebElement webelement) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", webelement);
		System.out.println("scrolling into view..." + webelement.getText());	
	}
	
	public static void elementWaitExplicitly(WebDriver driver , long waitTime , WebElement webelement) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(waitTime));
		wait.until(ExpectedConditions.visibilityOf(webelement));
		System.out.println("Explicit waiting for element " + waitTime);
	}
	
	public static void elementFluentWait(WebDriver driver, long waitTime , long pollingTime, WebElement webelement) {
		FluentWait<WebDriver> fluentwait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofMillis(waitTime))
				.pollingEvery(Duration.ofMillis(pollingTime)).ignoring(NoSuchElementException.class);
		fluentwait.until(ExpectedConditions.visibilityOf(webelement));
		System.out.println("Fluent waiting for element "+ waitTime);
	}
	
	public static String readDatafromExcel(String sheetName, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream myfile = new FileInputStream("D:\\testdata.xlsx");
		Sheet sheet = WorkbookFactory.create(myfile).getSheet(sheetName);
		String testdata = sheet.getRow(row).getCell(cell).getStringCellValue();
		System.out.println("reading the data from excel sheet " + testdata);
		return testdata;	
	}
	public static String readDatafromPropertiesFile(String key) throws IOException {
		Properties properties = new Properties();
		FileInputStream myfile = new 
				FileInputStream("C:\\Users\\dkwan\\Downloads\\Compressed\\8_Akanksha_Mam_Repository\\31stMayCoverFoxBDD\\src\\main\\resources\\config\\config.properties");
		properties.load(myfile);
		String value = properties.getProperty(key);
		System.out.println("reading key " + key + "and value is " + value);
		return value;
	}
	public static void dropDownHandling(WebElement webelement, String visibletext) {
		Select select = new Select(webelement);
		select.selectByVisibleText(visibletext);		
	}
}
