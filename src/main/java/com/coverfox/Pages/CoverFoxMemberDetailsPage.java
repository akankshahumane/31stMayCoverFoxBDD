package com.coverfox.Pages;



import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.coverfox.Utils.Utility;



public class CoverFoxMemberDetailsPage {
	
	@FindBy(id = "Age-You") private WebElement youDropdown;
	//@FindBy(id = "Age-Spouse") private WebElement spouseDropdown;
	//@FindBy(id = "Age-Son-0") private WebElement sondropdown;
	@FindBy(xpath = "//*[text()='Next']") private WebElement nextButtonOnMemberDetails;
	
	
	public CoverFoxMemberDetailsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void handlingDropdown(String age) throws EncryptedDocumentException, IOException {
		Utility.dropDownHandling(youDropdown, "" +age+ " years ");	
		//UtilityMethods.dropDownHandling(spouseDropdown, " "+age+ " years ");
		//UtilityMethods.dropDownHandling(sondropdown, " "+age+ " months ");
		System.out.println("Your Age is "+age);
		//System.out.println("Spouse Age is "+age);
		//System.out.println("Son Age is "+age);
	}
	
	public void clickOnMemberDetailsNextButton() {
		nextButtonOnMemberDetails.click();
		System.out.println("Click on Next Button of member details page");
	}

}
