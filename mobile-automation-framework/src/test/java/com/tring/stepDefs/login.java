package com.tring.stepDefs;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.tring.drivers.DriverManager;
import com.tring.pages.LoginActions;

import org.testng.Assert;

public class login {
    private AppiumDriver driver;
    private LoginActions loginPage;

    public login() {
        this.driver = DriverManager.getDriver();
        String platform = driver.getCapabilities().getPlatformName().toString();
        if ("iOS".equalsIgnoreCase(platform)) {
            loginPage = new com.tring.pages.ios.LoginPage(driver);
        } else {
            loginPage = new com.tring.pages.android.LoginPage(driver);
        }
    }

    @Given("app is launched")
    public void userIsOnLoginScreen() {
        // Assuming the app starts on the login screen
        // You can add assertions here to verify the login screen is displayed
    }

    @When("I login with username {string} and password {string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should see the home screen")
    public void userShouldBeLoggedInSuccessfully() {
        // Add assertions to verify successful login
        // For example, check for the presence of a logout button or home screen element
    }
}

