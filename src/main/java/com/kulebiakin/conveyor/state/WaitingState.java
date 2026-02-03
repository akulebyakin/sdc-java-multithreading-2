package com.kulebiakin.conveyor.state;

import com.kulebiakin.conveyor.conveyor.Conveyor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WaitingState implements ConveyorState {
    private static final Logger logger = LogManager.getLogger(WaitingState.class);

    @Override
    public void handle(Conveyor conveyor) {
        logger.info("Conveyor-{} finished waiting, moving to processing...", conveyor.getId());
        conveyor.setState(new ProcessingState());
    }

    @Override
    public String getStateName() {
        return "WAITING";
    }
}
