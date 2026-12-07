package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/Features/Login.feature"},
        glue = {"StepDefinations","AppHoooks"},
        plugin = {"pretty","html:target/MyReports/report.html","rerun:failedtest.txt"}

)

public class MyTestRunnner extends AbstractTestNGCucumberTests {

}
