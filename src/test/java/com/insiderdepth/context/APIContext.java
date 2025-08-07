package com.insiderdepth.context;

import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class APIContext {
    private static final Logger logger = LogManager.getLogger(APIContext.class);
    private static final ThreadLocal<APIContext> threadLocalContext = ThreadLocal.withInitial(APIContext::new);

    private Response response;
    private Object payload;

    public static APIContext getContext(){
        logger.debug("Retrieving APIContext instance");
        return threadLocalContext.get();
    }

    public static void clearContext(){
        logger.info("Clearing APIContext");
        threadLocalContext.remove();
    }

    public void setPayload(Object payload){
        this.payload = payload;
        logger.info("Set payload: {}", payload != null ? payload.toString() : "null");
    }

    public Object getPayload(){
        logger.debug("Retrieved payload");
        return payload;
    }

    public void setResponse(Response response){
        this.response = response;
        logger.info("Set response with status code: {}", response != null ? response.getStatusCode() : "null");
    }

    public Response getResponse(){
        logger.debug("Retrieved response");
        return response;
    }

}
