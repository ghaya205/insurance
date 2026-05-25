package com.insurance.entity;

import java.io.Serializable;

public class CarSubscription implements Serializable {
    private static final long serialVersionUID = 1L;

    private long id;
    private long userId;

    private String name;
    private String email;
    private String phone;
    private int age;
    private String cin;

    private String carType;
    private double carCost;
    private int carAge;

    private String formulaName;
    private long formuleId;

    private String statusLabel;

    // Financial
    private double totalHT;
    private double adminFees;
    private double taxes;
    private double totalTTC;
    private double monthlyPayment;

    public CarSubscription() {}

    // Getters & Setters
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

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }

    public double getCarCost() { return carCost; }
    public void setCarCost(double carCost) { this.carCost = carCost; }

    public int getCarAge() { return carAge; }
    public void setCarAge(int carAge) { this.carAge = carAge; }

    public String getFormulaName() { return formulaName; }
    public void setFormulaName(String formulaName) { this.formulaName = formulaName; }

    public long getFormuleId() { return formuleId; }
    public void setFormuleId(long formuleId) { this.formuleId = formuleId; }

    public String getStatusLabel() { return statusLabel; }
    public void setStatusLabel(String statusLabel) { this.statusLabel = statusLabel; }

    public double getTotalHT() { return totalHT; }
    public void setTotalHT(double totalHT) { this.totalHT = totalHT; }

    public double getAdminFees() { return adminFees; }
    public void setAdminFees(double adminFees) { this.adminFees = adminFees; }

    public double getTaxes() { return taxes; }
    public void setTaxes(double taxes) { this.taxes = taxes; }

    public double getTotalTTC() { return totalTTC; }
    public void setTotalTTC(double totalTTC) { this.totalTTC = totalTTC; }

    public double getMonthlyPayment() { return monthlyPayment; }
    public void setMonthlyPayment(double monthlyPayment) { this.monthlyPayment = monthlyPayment; }

    @Override
    public String toString() {
        return "Car[" + id + "] " + name + " | " + carType + " | " + statusLabel;
    }
}
