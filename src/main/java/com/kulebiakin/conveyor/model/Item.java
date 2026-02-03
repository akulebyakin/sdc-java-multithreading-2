package com.kulebiakin.conveyor.model;

public class Item {
    private final int id;
    private boolean qualityChecked;

    public Item(int id) {
        this.id = id;
        this.qualityChecked = false;
    }

    public int getId() {
        return id;
    }

    public boolean isQualityChecked() {
        return qualityChecked;
    }

    public void setQualityChecked(boolean qualityChecked) {
        this.qualityChecked = qualityChecked;
    }

    @Override
    public String toString() {
        return "Item-" + id;
    }
}
