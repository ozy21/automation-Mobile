package com.tring.drivers;

import com.tring.config.ConfigManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class LocalDriverFactory {

    public AppiumDriver createDriver(String platform) {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();
            String appiumServer = ConfigManager.get("appiumServer");
            if ("Android".equalsIgnoreCase(platform)) {
                caps.setCapability("platformName", ConfigManager.get("platformName"));
                caps.setCapability("platformVersion", ConfigManager.get("platformVersion"));
                caps.setCapability("deviceName", ConfigManager.get("deviceName"));
                caps.setCapability("automationName", ConfigManager.get("automationName"));
                caps.setCapability("app", ConfigManager.get("appPath"));
            } else if ("iOS".equalsIgnoreCase(platform)) {
                caps.setCapability("platformName", ConfigManager.get("ios.platformName"));
                caps.setCapability("platformVersion", ConfigManager.get("ios.platformVersion"));
                caps.setCapability("deviceName", ConfigManager.get("ios.deviceName"));
                caps.setCapability("automationName", ConfigManager.get("ios.automationName"));
                String udid = ConfigManager.get("ios.udid");
                if (udid != null && !udid.isEmpty()) caps.setCapability("udid", udid);
                String bundleId = ConfigManager.get("ios.bundleId");
                if (bundleId != null && !bundleId.isEmpty()) caps.setCapability("bundleId", bundleId);
                String iosApp = ConfigManager.get("ios.appPath");
                if (iosApp != null && !iosApp.isEmpty()) caps.setCapability("app", iosApp);
            }

            // common optional capabilities
            String newCommandTimeout = ConfigManager.get("newCommandTimeout");
            if (newCommandTimeout != null) caps.setCapability("newCommandTimeout", Integer.parseInt(newCommandTimeout));
            String noReset = ConfigManager.get("noReset");
            if (noReset != null) caps.setCapability("noReset", Boolean.parseBoolean(noReset));
            String fullReset = ConfigManager.get("fullReset");
            if (fullReset != null) caps.setCapability("fullReset", Boolean.parseBoolean(fullReset));

            return new AppiumDriver(new URL(appiumServer), caps);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
