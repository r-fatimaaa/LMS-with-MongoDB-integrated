package com.library;

import com.library.config.MongoDBConfig;
import com.library.ui.LoginUI;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Initialize MongoDB connection
        System.out.println("Library Management System");
        System.out.println("Connecting to MongoDB...");
        MongoDBConfig.getDatabase();
        
        // Start the application
        SwingUtilities.invokeLater(() -> {
            new LoginUI();
        });
        
        // Shutdown hook to close MongoDB connection
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            MongoDBConfig.close();
        }));
    }
}