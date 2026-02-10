package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		plugin={"pretty", "html:target/cucumber-report.html"},
		//features="classpath:features",
		features={"src\\test\\resources\\features"},

//				 features = {
//					        "src//test//resources//features//ProductListPage.feature",
//					        "src//test//resources//features//Cart.feature"
//					    },
		glue= {"stepdefinition","AppHooks"}
        //tags = "@AddToCart or @sanity"

		)
public class MyTestRunner {

}
