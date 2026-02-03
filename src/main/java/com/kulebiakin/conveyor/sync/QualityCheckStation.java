package com.kulebiakin.conveyor.sync;

import com.kulebiakin.conveyor.model.Item;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class QualityCheckStation {
    private static final Logger logger = LogManager.getLogger(QualityCheckStation.class);
    private final Semaphore semaphore;

    public QualityCheckStation(int permits) {
        this.semaphore = new Semaphore(permits);
        logger.info("Quality check station created with {} permits", permits);
    }

    public void checkQuality(Item item, int conveyorId) throws InterruptedException {
        logger.info("Conveyor-{} waiting for quality check station for {}...", conveyorId, item);

        semaphore.acquire();
        try {
            logger.info("Conveyor-{} acquired station, checking quality of {}", conveyorId, item);
            TimeUnit.MILLISECONDS.sleep(300);
            item.setQualityChecked(true);
            logger.info("Conveyor-{} completed quality check of {}", conveyorId, item);
        } finally {
            semaphore.release();
        }
    }
}
