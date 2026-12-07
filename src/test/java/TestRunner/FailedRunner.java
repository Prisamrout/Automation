package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        plugin = {
                "pretty",
                "html:target/MyReports/FailedReport.html"
        },
        features = "@target/failedtest.txt",
        glue = {"StepDefinations", "AppHoooks"}
)

    public class FailedRunner extends AbstractTestNGCucumberTests {

    }


