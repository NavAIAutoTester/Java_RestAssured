package navaneeth.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Alternative Cucumber runner using JUnit 4 ({@code @RunWith(Cucumber.class)}).
 * <p>
 * This class is not named {@code *Test}, so Surefire does not pick it up by default.
 * Run explicitly:
 * {@code mvn test -Dtest=CucumberJUnit4Runner}
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:features",
        glue = {"navaneeth.support", "navaneeth.stepdefs"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/junit4/cucumber.html",
                "json:target/cucumber-reports/junit4/cucumber.json"
        },
        tags = "not @wip"
)
public class CucumberJUnit4Runner {
}
