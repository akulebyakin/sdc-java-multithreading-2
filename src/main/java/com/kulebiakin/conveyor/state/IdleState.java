package com.kulebiakin.conveyor.state;

import com.kulebiakin.conveyor.conveyor.Conveyor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IdleState implements ConveyorState {
    private static final Logger logger = LogManager.getLogger(IdleState.class);

    @Override
    public void handle(Conveyor conveyor) {
        logger.info("Conveyor-{} is idle, preparing to work...", conveyor.getId());
        conveyor.setState(new WaitingState());
    }

    @Override
    public String getStateName() {
        return "IDLE";
    }
}
