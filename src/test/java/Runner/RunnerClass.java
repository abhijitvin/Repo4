package Runner;

//import io.cucumber.core.options.CucumberOptionsAnnotationParser;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/java/Features/UserLogin.feature"},
        glue = {"StepDefinations"},
        plugin = {"pretty"}

)
public class RunnerClass {

}
