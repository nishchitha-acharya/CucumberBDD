package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags="",features= {"src\\main\\java\\Features"}, 
glue = {"StepDefinition"},
plugin= {"pretty","html:target/htmlreport.html"})

public class RunnerClassForTags extends AbstractTestNGCucumberTests{

	
	
}

