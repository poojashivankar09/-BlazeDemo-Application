package com.blazedemo.utils;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private Properties properties;

    public ConfigReader() {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Could not load config.properties file!");
        }
    }

    // Get property value by key
    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    // Example helper methods for common properties
    public String getBaseUrl() {
        return getProperty("baseUrl");
    }

    public String getBrowser() {
        return getProperty("browser");
    }
}
