package Parallel;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


    @CucumberOptions(
            features = {"src/test/java/Features"},
            glue = {"Parallel","AppHoooks"},
            plugin = {"pretty","html:target/MyReports/report.html","rerun:target/failedtest.txt"}

    )

    public class ParallelRun extends AbstractTestNGCucumberTests {
        @Override
        @DataProvider (parallel = true)

        public Object [] [] scenarios()
        {
            return super.scenarios();
        }

    }


