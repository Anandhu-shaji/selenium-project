package com.nopcommerce.demo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties prop;
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);

    public ConfigReader() {
        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            prop.load(fis);
            logger.info("Configuration loaded successfully from {}", "src/main/resources/config.properties");
        } catch (IOException e) {
            logger.error("Failed to load config.properties file {}", "src/main/resources/config.properties", e);
            throw new RuntimeException("Failed to load config.properties file");
        }
    }

    public String getProperty(String key) {
        logger.debug("Reading property: {} = {}", key, prop.getProperty(key));
        return prop.getProperty(key);
    }
}
