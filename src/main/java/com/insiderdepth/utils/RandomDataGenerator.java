package com.insiderdepth.utils;

import com.github.javafaker.Faker;
import com.insiderdepth.constants.TestData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.regex.Pattern;

public class RandomDataGenerator {
    private static final Logger logger = LogManager.getLogger(RandomDataGenerator.class);
    private static final Faker faker = new Faker();

    public static String generateValidEmail(){
        String localPart = faker.name().username().replaceAll("[^a-zA-Z0-9._%+-]", "");
        if(localPart.length() > 64){
            localPart = localPart.substring(0,64);
        }
        String email = localPart + System.currentTimeMillis()+"@"+ TestData.EMAIL_DOMAIN;
        logger.debug("Generated email: {}", email);
        return email;
    }

    public static String generateValidUsername(){
        String username = faker.name().username().replaceAll("[^a-zA-Z0-9._%+-]", "");
        if(username.length() < 3){
            username = username + "user";
        } else if(username.length() > 30){
            username = username.substring(0, 30);
        }
        logger.debug("Generated username: {}", username);
        return username;
    }

    public static String generateValidPassword(){
        String password = faker.regexify("[A-Za-z0-9@#$%^&+=]{8,}");
        if(!Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$").matcher(password).matches()){
            password = "Test@123";
        }
        logger.debug("Generated password: ****");
        return password;
    }
}
