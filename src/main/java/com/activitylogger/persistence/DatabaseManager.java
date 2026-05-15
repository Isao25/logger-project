package com.activitylogger.persistence;

import com.activitylogger.model.LogEntry;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:activity_logs.db";

    public DatabaseManager() {
        createTableIfNeeded();
    }

    private void createTableIfNeeded() {
        String sql = """
            CREATE TABLE IF NOT EXISTS logs (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                timestamp TEXT NOT NULL,
                action TEXT NOT NULL,
                component TEXT NOT NULL,
                detail TEXT
            );
            """;
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error creando tabla logs: " + e.getMessage());
        }
    }

    public void insert(LogEntry entry) {
        String sql = "INSERT INTO logs(timestamp, action, component, detail) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entry.getTimestamp().toString());
            ps.setString(2, entry.getAction());
            ps.setString(3, entry.getComponent());
            ps.setString(4, entry.getDetail());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error insertando log: " + e.getMessage());
        }
    }

    public List<LogEntry> fetchLast100() {
        String sql = "SELECT id, timestamp, action, component, detail FROM logs ORDER BY id DESC LIMIT 100";
        List<LogEntry> result = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                LocalDateTime ts = LocalDateTime.parse(rs.getString("timestamp"));
                String action = rs.getString("action");
                String component = rs.getString("component");
                String detail = rs.getString("detail");
                result.add(new LogEntry(id, ts, action, component, detail));
            }
        } catch (SQLException e) {
            System.err.println("Error cargando logs: " + e.getMessage());
        }
        return result;
    }

    public void clearAll() {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute("DELETE FROM logs");
        } catch (SQLException e) {
            System.err.println("Error limpiando logs: " + e.getMessage());
        }
    }
}
