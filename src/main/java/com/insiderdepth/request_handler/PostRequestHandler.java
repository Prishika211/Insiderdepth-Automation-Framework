package com.insiderdepth.request_handler;

import com.insiderdepth.spec_manager.RequestSpecificationManager;
import com.insiderdepth.spec_manager.ResponseSpecificationManager;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.given;

public class PostRequestHandler {
    private static final Logger logger = LogManager.getLogger(PostRequestHandler.class);

    private PostRequestHandler(){}

    public static Response post(String path, Object body){
        logger.info("Preparing POST request to path: {}", path);
        logger.info("Request body: {}", body!=null? body.toString(): "null");

        Response response = given()
                .spec(RequestSpecificationManager.getRequestSpecification())
                .body(body)
                .post(path)
                .then()
                .spec(ResponseSpecificationManager.getResponseSpecification())
                .extract()
                .response();

        logger.info("Received response with status code: {}", response.getStatusCode());
        return response;
    }

    public static Response post(String path, Object body, String token){
        logger.info("Preparing POST request to path: {} with token", path);
        logger.info("Request body: {}", body!=null? body.toString(): "null");

        Response response = given()
                .spec(RequestSpecificationManager.getRequestSpecification())
                .header("Authorization", "Bearer"+token)
                .body(body)
                .post(path)
                .then()
                .spec(ResponseSpecificationManager.getResponseSpecification())
                .extract()
                .response();

        logger.info("Received response with status code: {}", response.getStatusCode());
        return response;
    }
}
