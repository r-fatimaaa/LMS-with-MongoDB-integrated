package com.library.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConfig {
    // CHANGE THIS TO YOUR DATABASE NAME!
    private static final String DATABASE_NAME = "library_management";
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    
    private static MongoClient mongoClient;
    private static MongoDatabase database;
    
    public static MongoDatabase getDatabase() {
        if (database == null) {
            try {
                mongoClient = MongoClients.create(CONNECTION_STRING);
                database = mongoClient.getDatabase(DATABASE_NAME);
                System.out.println("Yaaaaaayyyyyyyyyyyyyyyyyy-Connected to our Database->MongoDB: " + DATABASE_NAME);
            } catch (Exception e) {
                System.err.println("OOOOOOOOOOOOOOoooooppppps-Failed to connect to our DB->MongoDB: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return database;
    }
    
    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("Whopssss-Disconnected from MongoDB");
        }
    }
}