package com.mario.automation.core;

import com.mario.automation.utils.Logs;
import io.appium.java_client.android.AndroidDriver;

public class DriverManager {

    private static final ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    public static void setDriver(AndroidDriver driverThread) {
        if (driverThread != null)
            driver.set(driverThread);
        else
            Logs.error(DriverManager.class, "Driver won't stored because get a null value");
    }

    public static AndroidDriver getDriver() {
        return driver.get();
    }

    public static void killDriver() {
        try {
            AndroidDriver actualDriver = getDriver();
            if (actualDriver != null)
                actualDriver.quit();
        } catch (Exception e) {
            Logs.error(DriverManager.class, "Error in killing Android Driver: %s", e.getMessage());
        } finally {
            driver.remove();
        }
    }
}
