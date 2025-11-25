package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"src/test/resources/coverfoxFeatureFile/homePage.feature"},
    //C:\Users\dkwan\Downloads\Compressed\8_Akanksha_Mam_Repository\31stMayCoverFoxBDD\src\test\resources\coverfoxFeatureFile\homePage.feature
    glue = {"stepDefination", "hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/reports.html",
        "json:target/cucumber-reports/cucumber.json"
    },
    publish = true,
    dryRun = false
)
public class HealthInsuranceRunner extends AbstractTestNGCucumberTests {
}


