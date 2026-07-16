package com.tring.runners;

import com.tring.drivers.DriverManager;
import com.tring.drivers.LocalDriverFactory;
import com.tring.pages.android.LoginPage;
import com.tring.utils.LoggerUtil;
import com.tring.utils.TestDataReader;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({com.tring.listeners.TestListener.class})
public class TestRunner {

    private AppiumDriver driver;
    private Logger logger = LoggerUtil.getLogger(TestRunner.class);

    @BeforeClass
    public void setup() {
        driver = new LocalDriverFactory().createDriver("Android");
        DriverManager.setDriver(driver);
        logger.info("Driver created");
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        var map = TestDataReader.readJsonAsMap("testdata/login.json");
        return new Object[][]{{map.get("username"), map.get("password")}};
    }

    @Test(dataProvider = "loginData")
    public void sampleLoginTest(String username, String password) {
        LoginPage login = new LoginPage(driver);
        login.login(username, password);
        logger.info("Performed sample login action with {}", username);
    }

    @AfterClass
    public void teardown() {
        if (driver != null) driver.quit();
        DriverManager.removeDriver();
    }
}
