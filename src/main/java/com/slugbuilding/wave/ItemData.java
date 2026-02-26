package com.slugbuilding.wave;

public class ItemData {

    private final String taskType;
    private final int quantity;

    public ItemData(String taskType, int quantity) {
        this.taskType = taskType;
        this.quantity = quantity;
    }

    public String getTaskType() {
        return taskType;
    }

    public int getQuantity() {
        return quantity;
    }
}

