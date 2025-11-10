package stepDefination;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultiplePage {
	
	@When("I enter the Valid RTO number and click on view quotes button")
	public void i_enter_the_valid_rto_number_and_click_on_view_quotes_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("I enter the Valid RTO number and click on view quotes button");
	}

	@When("I enter the valid details and click on view quotes button")
	public void i_enter_the_valid_details_and_click_on_view_quotes_button() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I enter the valid details and click on view quotes button");
	}

	@Then("Matching results of Insaurance plans should be displayed")
	public void matching_results_of_insaurance_plans_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("Matching results of Insaurance plans should be displayed");
	}




}
