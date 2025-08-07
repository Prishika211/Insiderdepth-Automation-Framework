package com.insiderdepth.step_definitions;

import com.insiderdepth.context.APIContext;
import com.insiderdepth.exceptions.UnsupportedRequestTypeException;
import com.insiderdepth.request_handler.PostRequestHandler;
import com.insiderdepth.utils.ConfigurationReader;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class CommonStepsAPI {
    private static final Logger logger = LogManager.getLogger(CommonStepsAPI.class);
    private final APIContext apiContext;

    public CommonStepsAPI(APIContext apiContext){
        this.apiContext = apiContext;
    }

    @When("the user submits a {string} request")
    public void theUserSubmitsARequest(String requestType) {
        switch(requestType.toLowerCase()){
            case "registration"->{
                String endpoint = ConfigurationReader.getProperty("registerUser");
                Assert.assertNotNull(apiContext.getPayload(), "Request payload must not be null");
                Response response = PostRequestHandler.post(endpoint, apiContext.getPayload());
                apiContext.setResponse(response);
            }
            default-> throw new UnsupportedRequestTypeException("Unsupported POST request type: " + requestType);
        }
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode){
        int actualStatusCode = apiContext.getResponse().getStatusCode();
        Assert.assertEquals(actualStatusCode, expectedStatusCode);
        logger.info("Verified response status code: {}", actualStatusCode);
    }

    @And("the response should contain a success message")
    public void theResponseShouldContainAMessage() {
        Assert.assertNotNull(apiContext.getResponse(), "Response must not be null");
        apiContext.getResponse().then()
                .body("status", equalTo("success"))
                .body("message", equalTo("User registered successfully. Please check your email for verification."));
        logger.info("Verified success message in response");
    }

    @And("the response should contain an error message {string}")
    public void theResponseShouldContainAnErrorMessage(String errorMessage) {
        Assert.assertNotNull(apiContext.getResponse(), "Response must not be null");
        apiContext.getResponse().then()
                .body("details.message", hasItem(errorMessage));
        logger.info("Verified error message: {}", errorMessage);
    }

    @And("the response should include a valid access token")
    public void theResponseShouldIncludeAValidAccessToken() {
        Assert.assertNotNull(apiContext.getResponse(), "Response must not be null");
        apiContext.getResponse().then()
                .body("data.accessToken", notNullValue());
        logger.info("Verified presence of valid access token in response");
    }

    @And("the response should match the {string} JSON schema")
    public void theResponseShouldMatchTheJSONSchema(String arg0) {
        Assert.assertNotNull(apiContext.getResponse(), "Response must not be null");
        apiContext.getResponse().then()
                .body(matchesJsonSchemaInClasspath("schemas/register_success.json"));
        logger.info("Verified response matches user registration JSON schema");
    }

    @And("the response should match the error response JSON schema")
    public void theResponseShouldMatchTheErrorResponseJSONSchema() {
        Assert.assertNotNull(apiContext.getResponse(), "Response must not be null");
        apiContext.getResponse().then()
                .body(matchesJsonSchemaInClasspath("schemas/register_error.json"));
        logger.info("Verified response matches error response JSON schema");
    }


}
