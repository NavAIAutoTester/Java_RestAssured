package navaneeth.junit;

import navaneeth.support.ApiEndpoints;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Plain JUnit 5 tests using RestAssured directly (no Cucumber).
 * Demonstrates the same HTTP checks as in feature files, for comparison.
 */
class RestAssuredPlainJUnitTest {

    @Test
    @DisplayName("JSONPlaceholder: GET /posts/1 returns title and 200")
    void jsonPlaceholderGetPost() {
        given()
                .baseUri(ApiEndpoints.JSON_PLACEHOLDER)
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("userId", equalTo(1))
                .body("title", notNullValue());
    }

    @Test
    @DisplayName("JSONPlaceholder: GET /users/1 returns expected email")
    void jsonPlaceholderUserEmail() {
        given()
                .baseUri(ApiEndpoints.JSON_PLACEHOLDER)
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)
                .body("email", equalTo("Sincere@april.biz"));
    }
}
