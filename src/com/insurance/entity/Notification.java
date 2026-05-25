package com.insurance.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Notification implements Serializable {
    private static final long serialVersionUID = 1L;

    private long id;
    private long userId;
    private String message;
    private boolean seen;
    private String createdAt;

    public Notification() {}

    public Notification(long id, long userId, String message) {
        this.id = id;
        this.userId = userId;
        this.message = message;
        this.seen = false;
        this.createdAt = LocalDateTime.now().toString();
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isSeen() { return seen; }
    public void setSeen(boolean seen) { this.seen = seen; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override public String toString() { return message; }
}
