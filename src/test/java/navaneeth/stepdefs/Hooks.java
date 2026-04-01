package navaneeth.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import navaneeth.support.ApiWorld;

import static io.restassured.RestAssured.enableLoggingOfRequestAndResponseIfValidationFails;

/**
 * Demonstrates @Before / @After hooks and scenario lifecycle.
 */
public class Hooks {

    private final ApiWorld world;

    public Hooks(ApiWorld world) {
        this.world = world;
    }

    @Before(order = 0)
    public void enableRestAssuredReporting() {
        enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Before(order = 1)
    public void resetWorld() {
        world.requestSpec = null;
        world.response = null;
    }

    @After
    public void attachOnFailure(Scenario scenario) {
        if (scenario.isFailed() && world.response != null) {
            String body = world.response.asPrettyString();
            scenario.attach(body.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                    "application/json", "last-response.json");
        }
    }
}
