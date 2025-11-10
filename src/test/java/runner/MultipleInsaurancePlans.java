package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"src/test/resources/coverfoxFeatureFile"},
    glue = {"stepDefination"},
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    publish = true
)
public class MultipleInsaurancePlans extends AbstractTestNGCucumberTests {
}

