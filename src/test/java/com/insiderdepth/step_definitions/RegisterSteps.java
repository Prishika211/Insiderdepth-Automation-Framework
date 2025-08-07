package com.insiderdepth.step_definitions;

import com.insiderdepth.context.APIContext;
import com.insiderdepth.models.User;
import com.insiderdepth.utils.RandomDataGenerator;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.util.Map;

public class RegisterSteps {
    private static final Logger logger = LogManager.getLogger(RegisterSteps.class);
    private final APIContext apiContext;

    public RegisterSteps(APIContext apiContext){
        this.apiContext = apiContext;
        logger.debug("Initialized RegisterSteps with APIContext");
    }

    @Given("a new user with valid email, username and password")
    public void aNewUserWithValidEmailUsernameAndPassword() {
        User user = User.builder()
                .email(RandomDataGenerator.generateValidEmail())
                .username(RandomDataGenerator.generateValidUsername())
                .password(RandomDataGenerator.generateValidPassword())
                .build();

        apiContext.setPayload(user);
        logger.info("Created valid user payload: email={}, username={}, password=****", user.getEmail(), user.getUsername());
    }

    @Given("a new user with email {string}, username {string} and password {string}")
    public void aNewUserWithEmailUsernameAndPassword(String email, String username, String password) {
        User user = User.builder()
                .email(email.isEmpty() || email.equals("@empty") ? null : email)
                .username(username.isEmpty() || username.equals("@empty") ? null : username)
                .password(password.isEmpty() || password.equals("@empty") ? null : password)
                .build();
        Assert.assertNotNull(user, "User must not be null");
        apiContext.setPayload(user);
        logger.info("Created user payload: email={}, username={}, password=****",
                user.getEmail(), user.getUsername());
    }
}
