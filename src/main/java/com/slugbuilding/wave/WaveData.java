package com.slugbuilding.wave;

import java.util.ArrayList;
import java.util.List;

public class WaveData {

    private String pickWaveNumber;
    private final List<LpnData> lpns = new ArrayList<>();

    public String getPickWaveNumber() {
        return pickWaveNumber;
    }

    public void setPickWaveNumber(String pickWaveNumber) {
        this.pickWaveNumber = pickWaveNumber;
    }

    public List<LpnData> getLpns() {
        return lpns;
    }

    public void addLpn(LpnData lpn) {
        this.lpns.add(lpn);
    }
}

