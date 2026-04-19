package testrunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/Features",
        glue = "stepdefinitions",
        monochrome = true,
        //dryRun = true,
        plugin = {"pretty","html:testReport/cucumber-report.html","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)


public class CustomTestRunnerForProgramsPortal extends AbstractTestNGCucumberTests {

}
