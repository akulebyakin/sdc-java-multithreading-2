package com.kulebiakin.conveyor;

import com.kulebiakin.conveyor.config.ConfigReader;
import com.kulebiakin.conveyor.conveyor.Conveyor;
import com.kulebiakin.conveyor.conveyor.ConveyorTask;
import com.kulebiakin.conveyor.model.Item;
import com.kulebiakin.conveyor.sync.QualityCheckStation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Conveyor Synchronization System ===");

        ConfigReader config = new ConfigReader("src/main/resources/config.properties");
        int numConveyors = config.getNumberOfConveyors();
        int semaphorePermits = config.getSemaphorePermits();
        int itemsPerConveyor = config.getItemsToProcess();

        logger.info("Configuration: {} conveyors, {} semaphore permits, {} items each", numConveyors, semaphorePermits, itemsPerConveyor);

        CyclicBarrier barrier = new CyclicBarrier(numConveyors, () -> logger.info("=== BARRIER: All conveyors ready! Starting batch processing ==="));

        QualityCheckStation qualityStation = new QualityCheckStation(semaphorePermits);

        ExecutorService executor = Executors.newFixedThreadPool(numConveyors);
        List<Future<Integer>> futures = new ArrayList<>();

        for (int i = 1; i <= numConveyors; i++) {
            List<Item> items = createItems(i, itemsPerConveyor);
            Conveyor conveyor = new Conveyor(i, items, barrier, qualityStation);
            ConveyorTask task = new ConveyorTask(conveyor);
            futures.add(executor.submit(task));
        }

        int totalProcessed = 0;
        for (int i = 0; i < futures.size(); i++) {
            try {
                int count = futures.get(i).get(60, TimeUnit.SECONDS);
                totalProcessed += count;
                logger.info("Conveyor-{} result: {} items processed", i + 1, count);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Interrupted while waiting for conveyor {}", i + 1);
            } catch (ExecutionException e) {
                logger.error("Error in conveyor {}: {}", i + 1, e.getCause().getMessage());
            } catch (TimeoutException e) {
                logger.error("Timeout waiting for conveyor {}", i + 1);
            }
        }

        executor.shutdown();
        try {
            if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        logger.info("=== COMPLETE: Total items processed: {} ===", totalProcessed);
    }

    private static List<Item> createItems(int conveyorId, int count) {
        List<Item> items = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            items.add(new Item(conveyorId * 100 + i));
        }
        return items;
    }
}
