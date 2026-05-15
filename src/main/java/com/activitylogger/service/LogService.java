package com.activitylogger.service;

import com.activitylogger.model.LogEntry;
import com.activitylogger.persistence.DatabaseManager;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LogService {
    private static volatile LogService instance;
    private final ObservableList<LogEntry> logs = FXCollections.observableArrayList();
    private final DatabaseManager db = new DatabaseManager();
    private final ExecutorService writer = Executors.newSingleThreadExecutor();

    private LogService() {
        List<LogEntry> last = db.fetchLast100();
        logs.addAll(last);
    }

    public static LogService getInstance() {
        if (instance == null) {
            synchronized (LogService.class) {
                if (instance == null) {
                    instance = new LogService();
                }
            }
        }
        return instance;
    }

    public ObservableList<LogEntry> getLogs() {
        return logs;
    }

    public void log(String action, String component, String detail) {
        LogEntry entry = new LogEntry(LocalDateTime.now(), action, component, detail);
        Platform.runLater(() -> logs.add(0, entry));
        writer.submit(() -> db.insert(entry));
    }

    public void clearAll() {
        Platform.runLater(logs::clear);
        writer.submit(db::clearAll);
    }
}
