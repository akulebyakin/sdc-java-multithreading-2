package com.kulebiakin.conveyor.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);

    private final int numberOfConveyors;
    private final int semaphorePermits;
    private final int itemsToProcess;

    public ConfigReader(String filePath) {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
            logger.info("Configuration loaded from: {}", filePath);
        } catch (IOException e) {
            logger.error("Failed to load configuration: {}", e.getMessage());
            throw new ConfigurationException("Cannot load configuration: " + filePath, e);
        }

        this.numberOfConveyors = Integer.parseInt(properties.getProperty("number.of.conveyors", "4"));
        this.semaphorePermits = Integer.parseInt(properties.getProperty("semaphore.permits", "2"));
        this.itemsToProcess = Integer.parseInt(properties.getProperty("items.to.process", "5"));
    }

    public int getNumberOfConveyors() {
        return numberOfConveyors;
    }

    public int getSemaphorePermits() {
        return semaphorePermits;
    }

    public int getItemsToProcess() {
        return itemsToProcess;
    }
}
