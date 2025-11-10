package stepDefination;

import java.util.List;
import java.util.Map;

import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GmailLoginPage {
	@Given("I am on Gmail login page")
	public void i_am_on_gmail_login_page() {
	    // Write code here that turns the phrase above into concrete actions
	    Reporter.log("I am on Gmail login page", true);
	}

	@When("I enter username and password and click on login button")
	public void i_enter_username_and_password_and_click_on_login_button(io.cucumber.datatable.DataTable dataTable) {
	    // Write code here that turns the phrase above into concrete actions
	   List<List<String>> testlistData = dataTable.asLists();
	   List<String> user1 = testlistData.get(1);//getting user 1 information
	   String username1 = user1.get(0); // getting user 1 username
	  String password1 = user1.get(1); //getting user 1 password
	  Reporter.log(username1, true);
	  Reporter.log(password1, true);
	  
	  
	  List<Map<String, String>> testMapData = dataTable.asMaps();
	  System.out.println("==================");
	  System.out.println(testMapData.get(1).get("username"));
	  System.out.println("===================");
	}

	@Then("I navigate to inbox of gmail")
	public void i_navigate_to_inbox_of_gmail() {
	    // Write code here that turns the phrase above into concrete actions
	   Reporter.log("I navigate to inbox of gmail", true);
	}


}
