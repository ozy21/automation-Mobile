package com.tring.pages.android;

import com.tring.pages.common.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class LoginPage extends BasePage implements com.tring.pages.LoginActions {

    private By usernameField = By.id("com.example:id/username");
    private By passwordField = By.id("com.example:id/password");
    private By loginButton = By.id("com.example:id/login");

    public LoginPage(AppiumDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }
}
