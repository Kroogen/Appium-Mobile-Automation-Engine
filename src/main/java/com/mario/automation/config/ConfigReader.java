package com.mario.automation.config;

import com.mario.automation.utils.Logs;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();


    static {
        InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
        if (inputStream != null) {
            try {
                properties.load(inputStream);
            } catch (IOException e) {
                Logs.error(ConfigReader.class, "Error loading config file.", e);
                throw new RuntimeException("Error loading config.properties: " + e);
            }
        } else {
            Logs.error(ConfigReader.class, "Error loading config.properties");
            throw new RuntimeException("Unable to load config.properties");
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property " + key + " not found");
        }
        return value;
    }
}
