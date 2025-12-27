package service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import util.Logger; // Interface'i import etmeyi unutma

public class LogService implements Logger {

    @Override
    public void logInfo(String message) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[INFO - " + time + "] " + message);
    }

    public void logInfo(String message, String username) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[INFO - " + time + "] [User: " + username + "] " + message);
    }

    @Override
    public void logError(String message) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[ERROR - " + time + "] " + message);
    }
}