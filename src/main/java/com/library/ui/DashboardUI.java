package com.library.ui;

import com.library.services.BookService;

import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {
    private String username;
    private BookService bookService;
    
    public DashboardUI(String username) {
        this.username = username;
        this.bookService = new BookService();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Dashboard - " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 200, 100),
                    getWidth(), getHeight(), new Color(100, 200, 255)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        
        JLabel headerLabel = new JLabel("Library Management System");
        headerLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
        headerLabel.setForeground(new Color(50, 50, 150));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        mainPanel.add(headerLabel, gbc);
        
        JLabel userLabel = new JLabel("Logged in as: " + username);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        userLabel.setForeground(new Color(50, 50, 150));
        gbc.gridy = 1;
        mainPanel.add(userLabel, gbc);
        
        // Stats Label
        long totalBooks = bookService.getTotalBookCount();
        JLabel statsLabel = new JLabel("Total Books in Library: " + totalBooks);
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        statsLabel.setForeground(new Color(50, 50, 150));
        gbc.gridy = 2;
        mainPanel.add(statsLabel, gbc);
        
        JButton bookBtn = new JButton("Book Management");
        bookBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        bookBtn.setBackground(new Color(255, 100, 100));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setPreferredSize(new Dimension(200, 80));
        bookBtn.setFocusPainted(false);
        bookBtn.addActionListener(e -> new BookManagementUI());
        
        JButton refreshBtn = new JButton("Refresh Stats");
        refreshBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshBtn.setBackground(new Color(100, 200, 255));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setPreferredSize(new Dimension(200, 50));
        refreshBtn.setFocusPainted(false);
        refreshBtn.addActionListener(e -> {
            long count = bookService.getTotalBookCount();
            statsLabel.setText("Total Books in Library: " + count);
            JOptionPane.showMessageDialog(this, " Stats refreshed!");
        });
        
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logoutBtn.setBackground(new Color(255, 80, 80));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setPreferredSize(new Dimension(200, 80));
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", 
                    "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginUI();
            }
        });
        
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        mainPanel.add(bookBtn, gbc);
        
        gbc.gridx = 1;
        mainPanel.add(refreshBtn, gbc);
        
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        mainPanel.add(logoutBtn, gbc);
        
        add(mainPanel);
        setVisible(true);
    }
}