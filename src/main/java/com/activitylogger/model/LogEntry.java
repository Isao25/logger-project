package com.activitylogger.model;

import java.time.LocalDateTime;

public class LogEntry {
    private int id;
    private LocalDateTime timestamp;
    private String action;
    private String component;
    private String detail;

    public LogEntry(int id, LocalDateTime timestamp, String action, String component, String detail) {
        this.id = id;
        this.timestamp = timestamp;
        this.action = action;
        this.component = component;
        this.detail = detail;
    }

    public LogEntry(LocalDateTime timestamp, String action, String component, String detail) {
        this(0, timestamp, action, component, detail);
    }

    public int getId() { return id; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getAction() { return action; }
    public String getComponent() { return component; }
    public String getDetail() { return detail; }
}
