package navaneeth.support;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Shared scenario state for RestAssured (injected via cucumber-picocontainer).
 */
public class ApiWorld {

    public RequestSpecification requestSpec;
    public Response response;
}
