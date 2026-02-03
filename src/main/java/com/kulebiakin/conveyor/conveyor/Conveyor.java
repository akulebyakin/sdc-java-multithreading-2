package com.kulebiakin.conveyor.conveyor;

import com.kulebiakin.conveyor.model.Item;
import com.kulebiakin.conveyor.state.ConveyorState;
import com.kulebiakin.conveyor.state.IdleState;
import com.kulebiakin.conveyor.sync.QualityCheckStation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.concurrent.CyclicBarrier;

public class Conveyor {
    private static final Logger logger = LogManager.getLogger(Conveyor.class);

    private final int id;
    private ConveyorState state;
    private final List<Item> items;
    private final CyclicBarrier barrier;
    private final QualityCheckStation qualityStation;

    public Conveyor(int id, List<Item> items, CyclicBarrier barrier, QualityCheckStation qualityStation) {
        this.id = id;
        this.items = items;
        this.barrier = barrier;
        this.qualityStation = qualityStation;
        this.state = new IdleState();
        logger.info("Conveyor-{} created with {} items", id, items.size());
    }

    public void setState(ConveyorState state) {
        logger.info("Conveyor-{}: {} -> {}", id, this.state.getStateName(), state.getStateName());
        this.state = state;
    }

    public ConveyorState getState() {
        return state;
    }

    public int getId() {
        return id;
    }

    public List<Item> getItems() {
        return items;
    }

    public CyclicBarrier getBarrier() {
        return barrier;
    }

    public QualityCheckStation getQualityStation() {
        return qualityStation;
    }

    public void process() {
        state.handle(this);
    }
}
