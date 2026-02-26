package com.slugbuilding.domain;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "SLUG_TOTE")
public class SlugTote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SLUG_ID", nullable = false)
    private Slug slug;

    @Column(name = "TOTE_NUMBER", nullable = false)
    private String toteNumber;

    @Column(name = "TASK_NUMBER", nullable = false)
    private String taskNumber;

    @Column(name = "TOTE_STATUS", nullable = false)
    private String toteStatus = "Created";

    @Column(name = "CREATED_AT")
    private OffsetDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private OffsetDateTime updatedAt;

    @Column(name = "UPDATED_BY")
    private String updatedBy;

    @OneToMany(mappedBy = "tote", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ToteLpn> toteLpns = new ArrayList<>();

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

    public void addToteLpn(ToteLpn toteLpn) {
        this.toteLpns.add(toteLpn);
        toteLpn.setTote(this);
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public Slug getSlug() {
        return slug;
    }

    public void setSlug(Slug slug) {
        this.slug = slug;
    }

    public String getToteNumber() {
        return toteNumber;
    }

    public void setToteNumber(String toteNumber) {
        this.toteNumber = toteNumber;
    }

    public String getTaskNumber() {
        return taskNumber;
    }

    public void setTaskNumber(String taskNumber) {
        this.taskNumber = taskNumber;
    }

    public String getToteStatus() {
        return toteStatus;
    }

    public void setToteStatus(String toteStatus) {
        this.toteStatus = toteStatus;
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

    public List<ToteLpn> getToteLpns() {
        return toteLpns;
    }
}

