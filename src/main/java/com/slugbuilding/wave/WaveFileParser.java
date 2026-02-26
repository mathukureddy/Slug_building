package com.slugbuilding.wave;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Component
public class WaveFileParser {

    public WaveData parse(InputStream inputStream) throws IOException {
        WaveData waveData = new WaveData();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            LpnData currentLpn = null;

            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\^");
                if (parts.length == 0) {
                    continue;
                }
                String recordType = parts[0];

                switch (recordType) {
                    case "PCK" -> {
                        // pick wave number is at index 1 based on sample
                        if (parts.length > 1) {
                            waveData.setPickWaveNumber(parts[1]);
                        }
                    }
                    case "PAK" -> {
                        // can also derive pick wave number from PAK if needed
                        if (waveData.getPickWaveNumber() == null && parts.length > 1) {
                            waveData.setPickWaveNumber(parts[1]);
                        }
                    }
                    case "LPN" -> {
                        // new LPN header
                        if (parts.length > 2) {
                            currentLpn = new LpnData(parts[2]);
                            waveData.addLpn(currentLpn);
                        } else {
                            currentLpn = null;
                        }
                    }
                    case "ITM" -> {
                        if (currentLpn == null) {
                            break;
                        }
                        // task type is at index 1 (e.g. S1, B2, etc)
                        if (parts.length > 1) {
                            String taskType = parts[1];
                            int quantity = 0;
                            if (parts.length > 6) {
                                try {
                                    quantity = Integer.parseInt(parts[6]);
                                } catch (NumberFormatException ignored) {
                                }
                            }
                            currentLpn.addItem(new ItemData(taskType, quantity));
                        }
                    }
                    default -> {
                        // ignore other record types
                    }
                }
            }
        }
        return waveData;
    }
}

