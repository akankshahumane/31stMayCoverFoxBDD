package com.coverfox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverfoxResultPage {
	
	@FindBy(xpath = "//*[contains(text(), 'Health Insurance Plans')]") private WebElement textFeild;
	public CoverfoxResultPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public String gettingTextOnResultPage() {
		String searchresult = textFeild.getText();
		String[] temp = searchresult.split(" ");
		String finalResult = temp[0];
		return finalResult;
		
	}
}
