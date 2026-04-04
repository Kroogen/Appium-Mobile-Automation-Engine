package com.mario.automation.core;

import com.mario.automation.config.ConfigReader;
import com.mario.automation.utils.Logs;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.io.File;
import java.time.Duration;

public class DriverFactory {

    private static AppiumDriverLocalService service;

    public static AndroidDriver buildDriver() {
        Logs.info(DriverFactory.class, "Setting the Android Driver Configuration");
        final UiAutomator2Options caps = getDesiredCapabilities();
        AndroidDriver androidDriver;

        androidDriver = new AndroidDriver(service.getUrl(), caps);
        return androidDriver;
    }

    private static UiAutomator2Options getDesiredCapabilities() {
        final UiAutomator2Options caps = new UiAutomator2Options();
        final File apkFile = new File(ConfigReader.getProperty("app.path"));

        caps.setPlatformName(ConfigReader.getProperty("platform.name"));
        caps.setAutomationName(ConfigReader.getProperty("automation.name"));
        caps.setApp(apkFile.getAbsolutePath());
        caps.setAppWaitActivity(ConfigReader.getProperty("appMainActivity"));
        caps.setAvd(ConfigReader.getProperty("avd"));
        caps.setAvdLaunchTimeout(Duration.ofMinutes(1));
        caps.setAutoGrantPermissions(true);
        return caps;
    }

    public static void startServer() {
        Logs.info(DriverFactory.class, "Appium server starting...");
        AppiumServiceBuilder appiumServiceBuilder = new AppiumServiceBuilder();
        appiumServiceBuilder.withIPAddress(ConfigReader.getProperty("appium.url"));
        appiumServiceBuilder.usingPort(Integer.parseInt(ConfigReader.getProperty("port")));
        service = AppiumDriverLocalService.buildService(appiumServiceBuilder);
        service.start();
        Logs.info(DriverFactory.class, "Appium server started automatically");
    }

    public static void stopServer() {
        if (service != null) {
            service.stop();
            Logs.info(DriverFactory.class, "Appium server stopped automatically");
        }
    }
}

