package navaneeth.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import navaneeth.support.ApiEndpoints;
import navaneeth.support.ApiWorld;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Reusable steps demonstrating RestAssured: base URI, path params, query params,
 * headers, JSON body, status, JSON path, time, and DataTables.
 */
public class CommonApiSteps {

    private final ApiWorld world;

    public CommonApiSteps(ApiWorld world) {
        this.world = world;
    }

    @Given("the JSONPlaceholder API base URL is configured")
    public void jsonPlaceholderBase() {
        world.requestSpec = given().baseUri(ApiEndpoints.JSON_PLACEHOLDER);
    }

    @Given("header {string} is {string}")
    public void header(String name, String value) {
        world.requestSpec = req().header(name, value);
    }

    @Given("the request content type is JSON")
    public void contentTypeJson() {
        world.requestSpec = req().contentType(ContentType.JSON).accept(ContentType.JSON);
    }

    @When("I send GET {string}")
    public void getPath(String path) {
        world.response = req().when().get(path);
    }

    @When("I send GET {string} with path parameter {string} = {int}")
    public void getPathParam(String path, String name, int value) {
        world.response = req().pathParam(name, value).when().get(path);
    }

    @When("I send GET {string} with query parameters:")
    public void getWithQuery(String path, DataTable table) {
        RequestSpecification spec = req();
        for (Map<String, String> row : table.asMaps(String.class, String.class)) {
            spec = spec.queryParam(row.get("name"), row.get("value"));
        }
        world.response = spec.when().get(path);
    }

    @When("I send POST {string} with body:")
    public void postBody(String path, String body) {
        world.response = req().body(body).when().post(path);
    }

    @When("I send PUT {string} with body:")
    public void putBody(String path, String body) {
        world.response = req().body(body).when().put(path);
    }

    @When("I send PATCH {string} with body:")
    public void patchBody(String path, String body) {
        world.response = req().body(body).when().patch(path);
    }

    @When("I send DELETE {string}")
    public void deletePath(String path) {
        world.response = req().when().delete(path);
    }

    @Then("the response status should be {int}")
    public void status(int code) {
        world.response.then().statusCode(code);
    }

    @Then("the response time should be below {int} ms")
    public void responseTime(int ms) {
        world.response.then().time(lessThan((long) ms), TimeUnit.MILLISECONDS);
    }

    @Then("the JSON path {string} should equal string {string}")
    public void jsonPathString(String path, String expected) {
        world.response.then().body(path, equalTo(expected));
    }

    @Then("the JSON path {string} should equal integer {int}")
    public void jsonPathInt(String path, int expected) {
        world.response.then().body(path, equalTo(expected));
    }

    @Then("the JSON path {string} should exist")
    public void jsonPathExists(String path) {
        world.response.then().body(path, notNullValue());
    }

    @Then("the response body should contain string {string}")
    public void bodyContains(String fragment) {
        world.response.then().body(containsString(fragment));
    }

    @Then("the list at JSON path {string} should have size at least {int}")
    public void listMinSize(String path, int min) {
        List<?> list = world.response.jsonPath().getList(path);
        assertThat(list.size(), greaterThanOrEqualTo(min));
    }

    private RequestSpecification req() {
        if (world.requestSpec == null) {
            world.requestSpec = given();
        }
        return world.requestSpec;
    }
}
