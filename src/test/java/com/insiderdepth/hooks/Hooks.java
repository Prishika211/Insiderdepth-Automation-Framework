package com.insiderdepth.hooks;

import com.insiderdepth.context.APIContext;
import io.cucumber.java.After;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @After
    public void afterScenario(){
        logger.debug("Clearing APIContext after scenario");
        APIContext.clearContext();
    }
}
