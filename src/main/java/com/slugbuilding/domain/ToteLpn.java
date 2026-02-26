package com.slugbuilding.domain;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "TOTE_LPN")
public class ToteLpn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TOTE_ID", nullable = false)
    private SlugTote tote;

    @Column(name = "LPN_NUMBER", nullable = false)
    private String lpnNumber;

    @Column(name = "TOTE_COUNT")
    private int toteCount;

    @Column(name = "LPN_COUNT")
    private int lpnCount;

    @Column(name = "CREATED_AT")
    private OffsetDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private OffsetDateTime updatedAt;

    @Column(name = "UPDATED_BY")
    private String updatedBy;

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

    // Getters and setters

    public Long getId() {
        return id;
    }

    public SlugTote getTote() {
        return tote;
    }

    public void setTote(SlugTote tote) {
        this.tote = tote;
    }

    public String getLpnNumber() {
        return lpnNumber;
    }

    public void setLpnNumber(String lpnNumber) {
        this.lpnNumber = lpnNumber;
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
}

