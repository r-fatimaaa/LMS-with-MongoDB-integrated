package com.library.dao;

import com.library.config.MongoDBConfig;
import com.library.models.Book;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    private MongoCollection<Document> collection;
    
    public BookDAO() {
        collection = MongoDBConfig.getDatabase().getCollection("books");
    }
    
    public void addBook(Book book) {
        collection.insertOne(book.toDocument());
        System.out.println("{} Book added: " + book.getTitle());
    }
    
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try (MongoCursor<Document> cursor = collection.find().iterator()) {
            while (cursor.hasNext()) {
                books.add(new Book(cursor.next()));
            }
        }
        return books;
    }
    
    public Book findBookByISBN(String isbn) {
        Document doc = collection.find(Filters.eq("isbn", isbn)).first();
        return doc != null ? new Book(doc) : null;
    }
    
    public Book findBookById(String id) {
        Document doc = collection.find(Filters.eq("_id", new ObjectId(id))).first();
        return doc != null ? new Book(doc) : null;
    }
    
    public void updateBook(String id, String field, Object value) {
        Bson filter = Filters.eq("_id", new ObjectId(id));
        Bson update = Updates.set(field, value);
        collection.updateOne(filter, update);
        System.out.println("-> Book updated: " + field + " = " + value);
    }
    
    public void deleteBook(String id) {
        collection.deleteOne(Filters.eq("_id", new ObjectId(id)));
        System.out.println(" !!!Book deleted: " + id);
    }
    
    public List<Book> searchBooks(String query) {
        List<Book> books = new ArrayList<>();
        Bson filter = Filters.or(
            Filters.regex("title", query, "i"),
            Filters.regex("isbn", query, "i")
        );
        try (MongoCursor<Document> cursor = collection.find(filter).iterator()) {
            while (cursor.hasNext()) {
                books.add(new Book(cursor.next()));
            }
        }
        return books;
    }
    
    public long countBooks() {
        return collection.countDocuments();
    }
}