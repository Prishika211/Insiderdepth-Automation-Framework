package com.insiderdepth.spec_manager;

import com.insiderdepth.utils.ConfigurationReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RequestSpecificationManager {
    private static final Logger logger = LogManager.getLogger(RequestSpecificationManager.class);

    private RequestSpecificationManager(){}

    public static RequestSpecification getRequestSpecification(){
        RequestSpecification spec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri(ConfigurationReader.getProperty("api.baseUri"))
                .log(LogDetail.URI)
                .log(LogDetail.BODY)
                .build();

        logger.info("Created RequestSpecification with base URI: {}", ConfigurationReader.getProperty("api.baseUri"));
        return spec;
    }
}
