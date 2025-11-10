package com.coverfox.Pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverfoxAddressDetailsPage {
	
	@FindBy(className = "mp-input-text") private WebElement pincodeField;
	@FindBy(xpath = "//*[@id='want-expert']") private WebElement mobileNoField;
	@FindBy(className = "next-btn") private WebElement continueButtonOnAddressDetails;
	@FindBy(xpath = "//div[text()=' Please enter a valid pincode ']") private WebElement pinErrormsg;
	@FindBy(xpath = "//div[text()=' Please enter a valid mobile no. ']") private WebElement mobErrormsg;
	
	public CoverfoxAddressDetailsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void enteringPincode(String pincode) throws EncryptedDocumentException, IOException {
		pincodeField.sendKeys(pincode);
		System.out.println("Entered Pincode" +pincode);
		}
	public void enteringMobileNo(String mobileNo) throws EncryptedDocumentException, IOException {
		mobileNoField.sendKeys(mobileNo);
		System.out.println("entered mobile Number "+mobileNo);
	}
	public void clickOnContinueOnAddressDetails() {
		continueButtonOnAddressDetails.click();
		System.out.println("Click on Continue button of address details page");
	}
	
	public String getErrorPinmsg() {
		return pinErrormsg.getText();
	}
	
	public String getErrorMobmsg() {
		return mobErrormsg.getText();
	}

	
	

}
