package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src/test/resources/coverfoxFeatureFile/GmailLoginDataTable.feature"},
		glue = {"stepDefination"},
		plugin = {"pretty"},
		publish = true
		
		)
public class MultipleTestDataRunner extends AbstractTestNGCucumberTests {

}
