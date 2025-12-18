package Runner_Package;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

 @RunWith(Cucumber.class)
 @CucumberOptions(
        features = "src/test/resources/Features/MakeMyTrip.feature",
        glue = "makemytrip_poc",
        dryRun = false,
         plugin = {"pretty","html:target/reports/MMT-Home.html"}
)
public class RunMMT {



 }
