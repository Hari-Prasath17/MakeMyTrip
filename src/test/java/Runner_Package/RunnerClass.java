package Runner_Package;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
      features = "src/test/resources/Features",
       glue = "Step_Defenition",
        dryRun = false,
        plugin = {"pretty","html:target/reports/Orange-login.html"}
)

public class RunnerClass {
}
