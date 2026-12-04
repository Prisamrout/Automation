package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/Features/Actitime.feature"},
        glue = {"StepDefinations","AppHoooks"},
        plugin = {"pretty","html:target/MyReports/report.html"}

)

public class MyTestRunnner extends AbstractTestNGCucumberTests {

}
