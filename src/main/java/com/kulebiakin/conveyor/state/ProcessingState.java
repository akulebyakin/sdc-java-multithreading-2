package com.kulebiakin.conveyor.state;

import com.kulebiakin.conveyor.conveyor.Conveyor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProcessingState implements ConveyorState {
    private static final Logger logger = LogManager.getLogger(ProcessingState.class);

    @Override
    public void handle(Conveyor conveyor) {
        logger.info("Conveyor-{} finished processing, moving to completed...", conveyor.getId());
        conveyor.setState(new CompletedState());
    }

    @Override
    public String getStateName() {
        return "PROCESSING";
    }
}
