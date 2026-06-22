package com.library.models;

import org.bson.Document;
import org.bson.types.ObjectId;

public class Book {
    private String id;
    private String title;
    private String isbn;
    private int publicationYear;
    private String publisherId;
    private String categoryId;
    private String shelfId;
    private int totalCopies;
    private int availableCopies;
    
    public Book() {}
    
    public Book(Document doc) {
        this.id = doc.getObjectId("_id").toString();
        this.title = doc.getString("title");
        this.isbn = doc.getString("isbn");
        this.publicationYear = doc.getInteger("publication_year", 0);
        this.publisherId = doc.getString("publisher_id");
        this.categoryId = doc.getString("category_id");
        this.shelfId = doc.getString("shelf_id");
        this.totalCopies = doc.getInteger("total_copies", 0);
        this.availableCopies = doc.getInteger("available_copies", 0);
    }
    
    public Document toDocument() {
        Document doc = new Document();
        doc.append("title", title);
        doc.append("isbn", isbn);
        doc.append("publication_year", publicationYear);
        doc.append("publisher_id", publisherId);
        doc.append("category_id", categoryId);
        doc.append("shelf_id", shelfId);
        doc.append("total_copies", totalCopies);
        doc.append("available_copies", availableCopies);
        return doc;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public String getPublisherId() { return publisherId; }
    public void setPublisherId(String publisherId) { this.publisherId = publisherId; }
    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }
    public String getShelfId() { return shelfId; }
    public void setShelfId(String shelfId) { this.shelfId = shelfId; }
    public int getTotalCopies() { return totalCopies; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }
    
    @Override
    public String toString() {
        return "Book{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", isbn='" + isbn + '\'' +
                ", totalCopies=" + totalCopies +
                ", availableCopies=" + availableCopies +
                '}';
    }
}