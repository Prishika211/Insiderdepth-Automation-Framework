package com.insiderdepth.utils;

import com.insiderdepth.exceptions.ConfigurationFileNotFoundException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigurationReader {
    private static final Logger logger = LogManager.getLogger(ConfigurationReader.class);
    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "config.properties";

    static{
        try(InputStream input = ConfigurationReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)){
            if(input == null){
                logger.error("Unable to find {}", CONFIG_FILE);
                throw new ConfigurationFileNotFoundException("Configuration file not found: "+ CONFIG_FILE);
            }
            properties.load(input);
            logger.info("Successfully loaded configuration from {}", CONFIG_FILE);
        }catch (IOException e){
            logger.error("Failed to load configuration from {}: {}", CONFIG_FILE, e.getMessage(), e);
            throw new ConfigurationFileNotFoundException("Failed to load configuration file: "+ CONFIG_FILE, e);
        }
    }

    public static String getProperty(String key){
        String property = properties.getProperty(key);
        logger.debug("Retrieved property: {}", property);
        return property;
    }

    public static int getIntProperty(String key){
        Integer property = Integer.parseInt(properties.getProperty(key));
        logger.debug("Retrieved property: {}", property);
        return property;
    }

}
