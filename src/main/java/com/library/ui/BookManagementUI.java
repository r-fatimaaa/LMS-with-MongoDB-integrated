package com.library.ui;

import com.library.models.Book;
import com.library.services.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookManagementUI extends JFrame {
    private BookService bookService;
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    public BookManagementUI() {
        bookService = new BookService();
        initializeUI();
        loadBooks();
    }
    
    private void initializeUI() {
        setTitle("Book Management");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 240, 255));
        
        // Top Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(240, 240, 255));
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.addActionListener(e -> searchBooks());
        
        JButton searchBtn = createButton("Search", new Color(255, 200, 50));
        searchBtn.addActionListener(e -> searchBooks());
        
        JButton addBtn = createButton("Add Book", new Color(50, 200, 50));
        addBtn.addActionListener(e -> showAddBookDialog());
        
        JButton refreshBtn = createButton("Refresh", new Color(100, 100, 255));
        refreshBtn.addActionListener(e -> loadBooks());
        
        JButton deleteBtn = createButton("Delete", new Color(255, 80, 80));
        deleteBtn.addActionListener(e -> deleteBook());
        
        topPanel.add(searchLabel);
        topPanel.add(searchField);
        topPanel.add(searchBtn);
        topPanel.add(addBtn);
        topPanel.add(refreshBtn);
        topPanel.add(deleteBtn);
        
        // Table
        String[] columns = {"ID", "Title", "ISBN", "Year", "Total", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookTable = new JTable(tableModel);
        bookTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bookTable.setRowHeight(30);
        bookTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        bookTable.getSelectionModel().addListSelectionListener(e -> {
            // Enable/disable delete button based on selection
        });
        
        JScrollPane scrollPane = new JScrollPane(bookTable);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        return button;
    }
    
    private void loadBooks() {
        tableModel.setRowCount(0);
        try {
            List<Book> books = bookService.getAllBooks();
            for (Book book : books) {
                tableModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getIsbn(),
                    book.getPublicationYear(),
                    book.getTotalCopies(),
                    book.getAvailableCopies()
                });
            }
            if (books.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No books found in the database.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + ex.getMessage());
        }
    }
    
    private void searchBooks() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            loadBooks();
            return;
        }
        
        tableModel.setRowCount(0);
        try {
            List<Book> books = bookService.searchBooks(query);
            for (Book book : books) {
                tableModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getIsbn(),
                    book.getPublicationYear(),
                    book.getTotalCopies(),
                    book.getAvailableCopies()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error searching books: " + ex.getMessage());
        }
    }
    
    private void showAddBookDialog() {
        JDialog dialog = new JDialog(this, "Add New Book", true);
        dialog.setSize(450, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField titleField = new JTextField(20);
        JTextField isbnField = new JTextField(20);
        JTextField yearField = new JTextField(20);
        JTextField copiesField = new JTextField(20);
        
        int row = 0;
        gbc.gridy = row++;
        gbc.gridx = 0; 
        gbc.weightx = 0.3;
        panel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(titleField, gbc);
        
        gbc.gridy = row++;
        gbc.gridx = 0;
        gbc.weightx = 0.3;
        panel.add(new JLabel("ISBN:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(isbnField, gbc);
        
        gbc.gridy = row++;
        gbc.gridx = 0;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Year:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(yearField, gbc);
        
        gbc.gridy = row++;
        gbc.gridx = 0;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Copies:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(copiesField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);
        
        JButton saveBtn = new JButton("Save");
        saveBtn.setBackground(new Color(50, 200, 50));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setFocusPainted(false);
        saveBtn.setBorderPainted(false);
        
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBackground(new Color(255, 80, 80));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.weighty = 0.2;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(buttonPanel, gbc);
        
        saveBtn.addActionListener(e -> {
            try {
                if (titleField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Title is required!");
                    return;
                }
                if (isbnField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "ISBN is required!");
                    return;
                }
                
                Book book = new Book();
                book.setTitle(titleField.getText().trim());
                book.setIsbn(isbnField.getText().trim());
                book.setPublicationYear(Integer.parseInt(yearField.getText().trim()));
                book.setTotalCopies(Integer.parseInt(copiesField.getText().trim()));
                book.setAvailableCopies(book.getTotalCopies());
                
                bookService.addBook(book);
                loadBooks();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, ":) Book added successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for Year and Copies!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "!!! Error: " + ex.getMessage());
            }
        });
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void deleteBook() {
        int row = bookTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to delete!");
            return;
        }
        
        String id = (String) tableModel.getValueAt(row, 0);
        String title = (String) tableModel.getValueAt(row, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete:\n" + title + "?",
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                bookService.deleteBook(id);
                loadBooks();
                JOptionPane.showMessageDialog(this, ":( Book deleted successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "!!! Error deleting book: " + ex.getMessage());
            }
        }
    }
}