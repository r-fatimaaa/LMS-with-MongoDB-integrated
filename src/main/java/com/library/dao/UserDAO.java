package com.library.dao;

import com.library.config.MongoDBConfig;
import com.library.models.User;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;

public class UserDAO {
    private MongoCollection<Document> collection;
    
    public UserDAO() {
        collection = MongoDBConfig.getDatabase().getCollection("users");
    }
    
    public User findByUsername(String username) {
        Document doc = collection.find(Filters.eq("username", username)).first();
        return doc != null ? new User(doc) : null;
    }
    
    public boolean authenticate(String username, String password) {
        Document doc = collection.find(
            Filters.and(
                Filters.eq("username", username),
                Filters.eq("password", password)
            )
        ).first();
        return doc != null;
    }
    
    public void addUser(User user) {
        collection.insertOne(user.toDocument());
        System.out.println("{} User created: " + user.getUsername());
    }
}