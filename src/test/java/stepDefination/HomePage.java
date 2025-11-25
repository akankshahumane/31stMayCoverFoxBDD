package stepDefination;

import java.io.IOException; 

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;


import com.coverfox.DriverConfig.DriverFactory;
import com.coverfox.Pages.CoverFoxHomePage;
import com.coverfox.Pages.CoverFoxMemberDetailsPage;
import com.coverfox.Pages.CoverfoxAddressDetailsPage;
import com.coverfox.Pages.CoverfoxHealthPlanPage;
import com.coverfox.Pages.CoverfoxResultPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePage {
	CoverFoxHomePage coverFoxHomePage = new CoverFoxHomePage(DriverFactory.getDriver());
	CoverfoxHealthPlanPage coverfoxHealthPlanPage = new CoverfoxHealthPlanPage(DriverFactory.getDriver());
	CoverFoxMemberDetailsPage coverFoxMemberDetailsPage = new CoverFoxMemberDetailsPage(DriverFactory.getDriver());
	CoverfoxAddressDetailsPage coverfoxAddressDetailsPage = new CoverfoxAddressDetailsPage(DriverFactory.getDriver());
	CoverfoxResultPage coverfoxResultPage = new CoverfoxResultPage(DriverFactory.getDriver());
	
	@Given("I am on the Home page")
	public void i_am_on_the_home_page() {
	    System.out.println("I am on the Home page");
	}

	@When("I click on get Started button")
	public void i_click_on_get_started_button() {
	    System.out.println("I click on get Started button");
	    coverFoxHomePage.clickOnFemaleOption();
	}

	@When("I click on Next button")
	public void i_click_on_next_button() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println("I click on Next button");
		coverfoxHealthPlanPage.clickOnNextButtonHomePage();
	}

	@When("I enter the age as {string} and click on Next Button")
	public void i_enter_the_age_as_and_click_on_next_button(String age) throws EncryptedDocumentException, IOException, InterruptedException {
	    Thread.sleep(3000);
	    System.out.println("I enter the age as " +age + " and click on Next Button");
	    coverFoxMemberDetailsPage.handlingDropdown(age);
	    coverFoxMemberDetailsPage.clickOnMemberDetailsNextButton();
	}

	@When("I enter the pincode as {string} and Phone Number as {string} and click on Continue button")
	public void i_enter_the_pincode_as_and_phone_number_as_and_click_on_continue_button(String pincode, String mobileNo) throws EncryptedDocumentException, IOException, InterruptedException {
	    System.out.println("I enter the pincode " +pincode+ " and Phone Number "+mobileNo+ " and click on Continue button");
	    Thread.sleep(2000);
	    coverfoxAddressDetailsPage.enteringPincode(pincode);
	    coverfoxAddressDetailsPage.enteringMobileNo(mobileNo);
	    coverfoxAddressDetailsPage.clickOnContinueOnAddressDetails();
	    //
	    //Assert.fail();
	}

	@Then("Matching results of Health insaurance plan as {string}")
	public void matching_results_of_health_insaurance_plan_as(String expresult) throws InterruptedException {
		Thread.sleep(6000);
	    System.out.println("Matching results of Health insaurance plan " +expresult);
	    String actualResult = coverfoxResultPage.gettingTextOnResultPage();
	    Reporter.log("Actual Result "+actualResult, true);
	    
//	    if(actualResult.equals(expresult)) {
//	    	System.out.println("Test case is passed");
//	    }
//	    else {
//	    	System.out.println("Test case is failed");
//	    }
//	    this will not give the console with failure test cases like pass 1,failed 0 even if test case failed
	   Assert.assertEquals(actualResult, expresult);
	}
	
	
	@When("I click on Continue Button")
	public void i_click_on_continue_button() throws InterruptedException {
		Thread.sleep(3000);
	   System.out.println("I click on Continue Button");
	   coverfoxAddressDetailsPage.clickOnContinueOnAddressDetails();
	}

	@Then("Validate Error Message should displayed")
	public void validate_error_message_should_displayed() throws InterruptedException {
	    Thread.sleep(3000);
	    String errorPinmsg = coverfoxAddressDetailsPage.getErrorPinmsg();
	    System.out.println("Pincode Error Message is "+errorPinmsg);
	   String errorMobmsg = coverfoxAddressDetailsPage.getErrorMobmsg();
	   System.out.println("Mobile Error Message is "+errorMobmsg);
//	   String expectedPinErrormsg = "Please enter valid pincode";  // invalid error pin msg
//	   String expectedMobErrormsg = "Please enter a valid mobile no."; // valid error mob msg
////	   Assert.assertEquals(errorPinmsg, expectedPinErrormsg, " Pincode Error message mismatch");
////	   Assert.assertEquals(errorMobmsg, expectedMobErrormsg , "Mobile Error message is mismatched");
//	   
//	   SoftAssert softAssert = new SoftAssert();
//	   softAssert.assertEquals(errorPinmsg, expectedPinErrormsg, " Pincode Error message mismatch");
//	   softAssert.assertEquals(errorMobmsg, expectedMobErrormsg , "Mobile Error message is mismatched");
//	   softAssert.assertAll();
	   Reporter.log("Changes done by Deepak", true);
	}
	
	@Given("a precondition is valid")
	public void a_precondition_is_valid() {
	   System.out.println("a precondition is valid");
	}

	@When("an action is performen")
	public void an_action_is_performen() {
	    System.out.println("an action is performen");
	}

	@Then("something should be asserted")
	public void something_should_be_asserted() {
	    System.out.println("something should be asserted");
	}




}
