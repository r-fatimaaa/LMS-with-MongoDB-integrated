package com.library.services;

import com.library.dao.BookDAO;
import com.library.models.Book;
import java.util.List;

public class BookService {
    private BookDAO bookDAO;
    
    public BookService() {
        this.bookDAO = new BookDAO();
    }
    
    public void addBook(Book book) {
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (book.getIsbn() == null || book.getIsbn().trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN is required");
        }
        bookDAO.addBook(book);
    }
    
    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }
    
    public Book findBookByISBN(String isbn) {
        return bookDAO.findBookByISBN(isbn);
    }
    
    public Book findBookById(String id) {
        return bookDAO.findBookById(id);
    }
    
    public List<Book> searchBooks(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllBooks();
        }
        return bookDAO.searchBooks(query.trim());
    }
    
    public void deleteBook(String id) {
        bookDAO.deleteBook(id);
    }
    
    public long getTotalBookCount() {
        return bookDAO.countBooks();
    }
}