package com.insurance.entity;

import java.io.Serializable;

public class Status implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String PENDING   = "PENDING";
    public static final String APPROVED  = "APPROVED";
    public static final String REJECTED  = "REJECTED";
    public static final String IN_REVIEW = "IN_REVIEW";

    private long id;
    private String label;

    public Status() {}
    public Status(long id, String label) { this.id = id; this.label = label; }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    @Override public String toString() { return label; }
}
