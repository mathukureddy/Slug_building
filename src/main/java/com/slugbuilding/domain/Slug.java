package com.slugbuilding.domain;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "SLUG")
public class Slug {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "SLUG_NUMBER", nullable = false, unique = true)
    private String slugNumber;

    @Column(name = "PICK_WAVE_NUMBER", nullable = false)
    private String pickWaveNumber;

    @Column(name = "SLUG_TYPE", nullable = false)
    private String slugType;

    @Column(name = "SLUG_STATUS", nullable = false)
    private String slugStatus = "Created";

    @Column(name = "OVERSIZE_SLUG_FLAG", nullable = false)
    private boolean oversizeSlugFlag;

    @Column(name = "BATCH_NUMBER")
    private String batchNumber;

    @Column(name = "TOTE_COUNT")
    private int toteCount;

    @Column(name = "LPN_COUNT")
    private int lpnCount;

    @Column(name = "PACK_WAVE_NUMBER")
    private String packWaveNumber;

    @Column(name = "CREATED_AT")
    private OffsetDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private OffsetDateTime updatedAt;

    @Column(name = "UPDATED_BY")
    private String updatedBy;

    @OneToMany(mappedBy = "slug", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SlugTote> totes = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        OffsetDateTime now = OffsetDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }

    public void addTote(SlugTote tote) {
        this.totes.add(tote);
        tote.setSlug(this);
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getSlugNumber() {
        return slugNumber;
    }

    public void setSlugNumber(String slugNumber) {
        this.slugNumber = slugNumber;
    }

    public String getPickWaveNumber() {
        return pickWaveNumber;
    }

    public void setPickWaveNumber(String pickWaveNumber) {
        this.pickWaveNumber = pickWaveNumber;
    }

    public String getSlugType() {
        return slugType;
    }

    public void setSlugType(String slugType) {
        this.slugType = slugType;
    }

    public String getSlugStatus() {
        return slugStatus;
    }

    public void setSlugStatus(String slugStatus) {
        this.slugStatus = slugStatus;
    }

    public boolean isOversizeSlugFlag() {
        return oversizeSlugFlag;
    }

    public void setOversizeSlugFlag(boolean oversizeSlugFlag) {
        this.oversizeSlugFlag = oversizeSlugFlag;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public int getToteCount() {
        return toteCount;
    }

    public void setToteCount(int toteCount) {
        this.toteCount = toteCount;
    }

    public int getLpnCount() {
        return lpnCount;
    }

    public void setLpnCount(int lpnCount) {
        this.lpnCount = lpnCount;
    }

    public String getPackWaveNumber() {
        return packWaveNumber;
    }

    public void setPackWaveNumber(String packWaveNumber) {
        this.packWaveNumber = packWaveNumber;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public List<SlugTote> getTotes() {
        return totes;
    }
}

