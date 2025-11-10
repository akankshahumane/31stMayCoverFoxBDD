package com.coverfox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverfoxHealthPlanPage {
	//variable
	//@FindBy(xpath = "//*[text()='Husband']") private WebElement husbandOption;
	//@FindBy(xpath = "//*[text()='Son']") private WebElement sonOption;
	@FindBy(xpath = "//*[text()=' Next ']") private WebElement nextButtonOnHomePage;
	
	//constructor
	public CoverfoxHealthPlanPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//method
	
//	public void clickOnOptions() {
//		//husbandOption.click();
//		//sonOption.click();
//		System.out.println("Click on Husband and son option");
//		
//	}
//	
	public void clickOnNextButtonHomePage() {
		nextButtonOnHomePage.click();
		System.out.println("click on Home page next button");
	}
	
	
	

}
