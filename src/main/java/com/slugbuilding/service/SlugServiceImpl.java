package com.slugbuilding.service;

import com.slugbuilding.domain.Slug;
import com.slugbuilding.domain.SlugConfiguration;
import com.slugbuilding.domain.SlugTote;
import com.slugbuilding.domain.ToteLpn;
import com.slugbuilding.repository.SlugConfigurationRepository;
import com.slugbuilding.repository.SlugRepository;
import com.slugbuilding.wave.ItemData;
import com.slugbuilding.wave.LpnData;
import com.slugbuilding.wave.WaveData;
import com.slugbuilding.wave.WaveFileParser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class SlugServiceImpl implements SlugService {

    private static final String CONFIG_MAX_TOTES = "MAX_TOTES_PER_SLUG";

    private final SlugRepository slugRepository;
    private final SlugConfigurationRepository configurationRepository;
    private final WaveFileParser waveFileParser;
    private final AtomicInteger slugSequence = new AtomicInteger(1);
    private final AtomicInteger batchSequence = new AtomicInteger(1);

    @Value("${slug.max-totes-per-slug-default:10}")
    private int maxTotesPerSlugDefault;

    public SlugServiceImpl(SlugRepository slugRepository,
                           SlugConfigurationRepository configurationRepository,
                           WaveFileParser waveFileParser) {
        this.slugRepository = slugRepository;
        this.configurationRepository = configurationRepository;
        this.waveFileParser = waveFileParser;
    }

    @Override
    @Transactional
    public int buildSlugs(MultipartFile waveFile) {
        try {
            WaveData waveData = waveFileParser.parse(waveFile.getInputStream());
            if (waveData.getPickWaveNumber() == null) {
                throw new IllegalArgumentException("Pick wave number not found in wave file");
            }
            int maxTotes = resolveMaxTotesPerSlug();

            List<Slug> slugs = new ArrayList<>();

            for (LpnData lpn : waveData.getLpns()) {
                buildSlugsForLpn(waveData.getPickWaveNumber(), lpn, maxTotes, slugs);
            }

            slugRepository.saveAll(slugs);
            return slugs.size();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to parse wave file", e);
        }
    }

    private int resolveMaxTotesPerSlug() {
        Optional<SlugConfiguration> config = configurationRepository.findByParamName(CONFIG_MAX_TOTES);
        if (config.isPresent()) {
            try {
                return Integer.parseInt(config.get().getParamValue());
            } catch (NumberFormatException ignored) {
            }
        }
        return maxTotesPerSlugDefault;
    }

    private void buildSlugsForLpn(String pickWaveNumber,
                                  LpnData lpn,
                                  int maxTotesPerSlug,
                                  List<Slug> slugsOut) {

        // group items by taskType
        Map<String, List<ItemData>> byTaskType = lpn.getItems().stream()
                .collect(Collectors.groupingBy(ItemData::getTaskType));

        // filter only S* or B* task types
        Map<String, List<ItemData>> eligibleTasks = byTaskType.entrySet().stream()
                .filter(e -> !e.getKey().isEmpty())
                .filter(e -> {
                    char c = Character.toUpperCase(e.getKey().charAt(0));
                    return c == 'S' || c == 'B';
                })
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        if (eligibleTasks.isEmpty()) {
            return;
        }

        // Standard tasks (S*)
        List<String> standardTasks = eligibleTasks.keySet().stream()
                .filter(k -> Character.toUpperCase(k.charAt(0)) == 'S')
                .sorted()
                .toList();

        if (!standardTasks.isEmpty()) {
            createStandardSlug(pickWaveNumber, lpn, standardTasks, maxTotesPerSlug, slugsOut);
        }

        // Batch tasks (B*)
        List<String> batchTasks = eligibleTasks.keySet().stream()
                .filter(k -> Character.toUpperCase(k.charAt(0)) == 'B')
                .sorted()
                .toList();

        if (!batchTasks.isEmpty()) {
            createBatchSlugs(pickWaveNumber, lpn, batchTasks, maxTotesPerSlug, slugsOut);
        }
    }

    private void createStandardSlug(String pickWaveNumber,
                                    LpnData lpn,
                                    List<String> standardTasks,
                                    int maxTotesPerSlug,
                                    List<Slug> slugsOut) {

        Slug slug = new Slug();
        slug.setPickWaveNumber(pickWaveNumber);
        slug.setSlugNumber(generateSlugNumber(pickWaveNumber));
        slug.setSlugType(standardTasks.size() == 1
                ? "Standard_OneOfOne_Slug"
                : "Standard_MultiTote_Slug");

        int toteIdx = 1;
        for (String task : standardTasks) {
            SlugTote tote = new SlugTote();
            tote.setTaskNumber(task);
            tote.setToteNumber(generateToteNumber(pickWaveNumber, toteIdx++));

            ToteLpn toteLpn = new ToteLpn();
            toteLpn.setLpnNumber(lpn.getLpnNumber());
            toteLpn.setLpnCount(1);
            toteLpn.setToteCount(1);

            tote.addToteLpn(toteLpn);
            slug.addTote(tote);
        }

        slug.setToteCount(slug.getTotes().size());
        slug.setLpnCount(1);
        slug.setOversizeSlugFlag(slug.getToteCount() > maxTotesPerSlug);

        slugsOut.add(slug);
    }

    private void createBatchSlugs(String pickWaveNumber,
                                  LpnData lpn,
                                  List<String> batchTasks,
                                  int maxTotesPerSlug,
                                  List<Slug> slugsOut) {

        for (String task : batchTasks) {
            Slug slug = new Slug();
            slug.setPickWaveNumber(pickWaveNumber);
            slug.setSlugNumber(generateSlugNumber(pickWaveNumber));
            slug.setSlugType("Batch_OneOfOne_Slug");
            slug.setBatchNumber(generateBatchNumber());

            SlugTote tote = new SlugTote();
            tote.setTaskNumber(task);
            tote.setToteNumber(generateToteNumber(pickWaveNumber, 1));

            ToteLpn toteLpn = new ToteLpn();
            toteLpn.setLpnNumber(lpn.getLpnNumber());
            toteLpn.setLpnCount(1);
            toteLpn.setToteCount(1);

            tote.addToteLpn(toteLpn);
            slug.addTote(tote);

            slug.setToteCount(1);
            slug.setLpnCount(1);
            slug.setOversizeSlugFlag(slug.getToteCount() > maxTotesPerSlug);

            slugsOut.add(slug);
        }
    }

    private String generateSlugNumber(String pickWaveNumber) {
        int seq = slugSequence.getAndIncrement();
        return pickWaveNumber + "-" + String.format("%04d", seq);
    }

    private String generateToteNumber(String pickWaveNumber, int toteIndex) {
        return "TOTE-" + pickWaveNumber + "-" + String.format("%03d", toteIndex);
    }

    private String generateBatchNumber() {
        return String.format("%05d", batchSequence.getAndIncrement());
    }
}

