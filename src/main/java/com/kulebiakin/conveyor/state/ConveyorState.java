package com.kulebiakin.conveyor.state;

import com.kulebiakin.conveyor.conveyor.Conveyor;

public interface ConveyorState {
    void handle(Conveyor conveyor);

    String getStateName();
}
