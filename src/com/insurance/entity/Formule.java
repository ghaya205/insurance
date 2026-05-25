package com.insurance.entity;

import java.io.Serializable;

public class Formule implements Serializable {
    private static final long serialVersionUID = 1L;

    private long id;
    private String name;
    private String description;
    private double price;
    private String startDate;
    private String endDate;

    // Coverages
    private boolean coverageDeces;
    private boolean coverageVol;
    private boolean coverageIncendie;
    private boolean coverageBrisGlace;

    private double coverageDecesAmount;
    private double coverageVolAmount;
    private double coverageIncendieAmount;
    private double coverageBrisGlaceAmount;

    public Formule() {}

    public Formule(long id, String name, String description, double price) {
        this.id = id; this.name = name;
        this.description = description; this.price = price;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public boolean isCoverageDeces() { return coverageDeces; }
    public void setCoverageDeces(boolean v) { this.coverageDeces = v; }

    public boolean isCoverageVol() { return coverageVol; }
    public void setCoverageVol(boolean v) { this.coverageVol = v; }

    public boolean isCoverageIncendie() { return coverageIncendie; }
    public void setCoverageIncendie(boolean v) { this.coverageIncendie = v; }

    public boolean isCoverageBrisGlace() { return coverageBrisGlace; }
    public void setCoverageBrisGlace(boolean v) { this.coverageBrisGlace = v; }

    public double getCoverageDecesAmount() { return coverageDecesAmount; }
    public void setCoverageDecesAmount(double v) { this.coverageDecesAmount = v; }

    public double getCoverageVolAmount() { return coverageVolAmount; }
    public void setCoverageVolAmount(double v) { this.coverageVolAmount = v; }

    public double getCoverageIncendieAmount() { return coverageIncendieAmount; }
    public void setCoverageIncendieAmount(double v) { this.coverageIncendieAmount = v; }

    public double getCoverageBrisGlaceAmount() { return coverageBrisGlaceAmount; }
    public void setCoverageBrisGlaceAmount(double v) { this.coverageBrisGlaceAmount = v; }

    @Override public String toString() { return name + " - " + price + " TND"; }
}
