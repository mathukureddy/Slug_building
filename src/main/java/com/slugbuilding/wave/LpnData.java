package com.slugbuilding.wave;

import java.util.ArrayList;
import java.util.List;

public class LpnData {

    private final String lpnNumber;
    private final List<ItemData> items = new ArrayList<>();

    public LpnData(String lpnNumber) {
        this.lpnNumber = lpnNumber;
    }

    public String getLpnNumber() {
        return lpnNumber;
    }

    public List<ItemData> getItems() {
        return items;
    }

    public void addItem(ItemData item) {
        this.items.add(item);
    }
}

