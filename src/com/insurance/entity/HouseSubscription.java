package com.insurance.entity;

import java.io.Serializable;

public class HouseSubscription implements Serializable {
    private static final long serialVersionUID = 1L;

    private long id;
    private long userId;

    private String name;
    private String email;
    private String phone;
    private int age;

    private double surfaceArea;
    private int roomCount;

    private String statusLabel;

    // Coverages
    private boolean coverageFire;
    private boolean coverageTheft;
    private boolean coverageWaterDamage;

    private double coverageFireAmount;
    private double coverageTheftAmount;
    private double coverageWaterDamageAmount;

    // Financial
    private double totalTTC;
    private double monthlyPayment;

    public HouseSubscription() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getSurfaceArea() { return surfaceArea; }
    public void setSurfaceArea(double surfaceArea) { this.surfaceArea = surfaceArea; }

    public int getRoomCount() { return roomCount; }
    public void setRoomCount(int roomCount) { this.roomCount = roomCount; }

    public String getStatusLabel() { return statusLabel; }
    public void setStatusLabel(String statusLabel) { this.statusLabel = statusLabel; }

    public boolean isCoverageFire() { return coverageFire; }
    public void setCoverageFire(boolean coverageFire) { this.coverageFire = coverageFire; }

    public boolean isCoverageTheft() { return coverageTheft; }
    public void setCoverageTheft(boolean coverageTheft) { this.coverageTheft = coverageTheft; }

    public boolean isCoverageWaterDamage() { return coverageWaterDamage; }
    public void setCoverageWaterDamage(boolean coverageWaterDamage) { this.coverageWaterDamage = coverageWaterDamage; }

    public double getCoverageFireAmount() { return coverageFireAmount; }
    public void setCoverageFireAmount(double v) { this.coverageFireAmount = v; }

    public double getCoverageTheftAmount() { return coverageTheftAmount; }
    public void setCoverageTheftAmount(double v) { this.coverageTheftAmount = v; }

    public double getCoverageWaterDamageAmount() { return coverageWaterDamageAmount; }
    public void setCoverageWaterDamageAmount(double v) { this.coverageWaterDamageAmount = v; }

    public double getTotalTTC() { return totalTTC; }
    public void setTotalTTC(double totalTTC) { this.totalTTC = totalTTC; }

    public double getMonthlyPayment() { return monthlyPayment; }
    public void setMonthlyPayment(double monthlyPayment) { this.monthlyPayment = monthlyPayment; }

    @Override
    public String toString() {
        return "House[" + id + "] " + name + " | " + roomCount + " rooms | " + statusLabel;
    }
}
