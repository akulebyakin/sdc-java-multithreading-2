package com.kulebiakin.conveyor.state;

import com.kulebiakin.conveyor.conveyor.Conveyor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CompletedState implements ConveyorState {
    private static final Logger logger = LogManager.getLogger(CompletedState.class);

    @Override
    public void handle(Conveyor conveyor) {
        logger.info("Conveyor-{} is already completed.", conveyor.getId());
    }

    @Override
    public String getStateName() {
        return "COMPLETED";
    }
}
