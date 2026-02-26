package com.slugbuilding.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "SLUG_CONFIGURATION")
public class SlugConfiguration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "PARAM_NAME", nullable = false, unique = true)
    private String paramName;

    @Column(name = "PARAM_VALUE", nullable = false)
    private String paramValue;

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getParamName() {
        return paramName;
    }

    public void setParamName(String paramName) {
        this.paramName = paramName;
    }

    public String getParamValue() {
        return paramValue;
    }

    public void setParamValue(String paramValue) {
        this.paramValue = paramValue;
    }
}

