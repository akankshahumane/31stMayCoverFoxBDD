package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"C:\\New folder\\31stMayCoverFoxBDD\\src\\test\\resources\\coverfoxFeatureFile\\homePage.feature"},
    glue = {"stepDefination", "hooks"},
    plugin = {"pretty", "html:target/cucumber-reports/reports.html"},
    publish = true,
    dryRun = false
)
public class HealthInsuranceRunner extends AbstractTestNGCucumberTests {
}

