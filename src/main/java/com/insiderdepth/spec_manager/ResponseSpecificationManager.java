package com.insiderdepth.spec_manager;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResponseSpecificationManager {
    private static final Logger logger = LogManager.getLogger(ResponseSpecificationManager.class);

    private ResponseSpecificationManager(){}

    public static ResponseSpecification getResponseSpecification() {
        ResponseSpecification spec = new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .log(LogDetail.BODY)
                .build();
        logger.info("Created ResponseSpecification without status code validation");
        return spec;
    }
}
