package hooks;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;

import com.coverfox.DriverConfig.DriverFactory;
import com.coverfox.Utils.Utility;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;



public class Hooks {
	
	
	@Before
	public void launchBrowser() throws IOException {
		DriverFactory.initBrowser(Utility.readDatafromPropertiesFile("browser"));
	}
	
	@After(order = 1)
	public void teardown() {
		DriverFactory.getDriver().quit();
		Reporter.log("Closing Browser", true);
	}
	
	@After(order = 2)
	public void takesScreenshot(Scenario scenorio) {
		boolean result = scenorio.isFailed();
		if(result) {
		byte[] ss = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
		scenorio.attach(ss, "image/png", scenorio.getName());
		Reporter.log("taking screenshot ", true);
		}
	}

}
