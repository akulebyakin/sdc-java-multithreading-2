package com.kulebiakin.conveyor.conveyor;

import com.kulebiakin.conveyor.model.Item;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public class ConveyorTask implements Callable<Integer> {
    private static final Logger logger = LogManager.getLogger(ConveyorTask.class);
    private final Conveyor conveyor;

    public ConveyorTask(Conveyor conveyor) {
        this.conveyor = conveyor;
    }

    @Override
    public Integer call() throws Exception {
        int processedCount = 0;

        logger.info("Conveyor-{} starting in state: {}", conveyor.getId(), conveyor.getState().getStateName());

        conveyor.process();

        logger.info("Conveyor-{} waiting at barrier...", conveyor.getId());
        conveyor.getBarrier().await();
        logger.info("Conveyor-{} passed barrier!", conveyor.getId());

        conveyor.process();

        for (Item item : conveyor.getItems()) {
            logger.info("Conveyor-{} processing {}", conveyor.getId(), item);
            TimeUnit.MILLISECONDS.sleep(100);
            conveyor.getQualityStation().checkQuality(item, conveyor.getId());
            processedCount++;
        }

        conveyor.process();

        logger.info("Conveyor-{} finished. Processed {} items.", conveyor.getId(), processedCount);
        return processedCount;
    }
}
