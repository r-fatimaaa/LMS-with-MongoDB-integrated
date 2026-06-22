package com.library.models;

import org.bson.Document;

public class User {
    private String id;
    private String username;
    private String password;
    private String role;
    private String memberId;
    
    public User() {}
    
    public User(Document doc) {
        this.id = doc.getObjectId("_id").toString();
        this.username = doc.getString("username");
        this.password = doc.getString("password");
        this.role = doc.getString("role");
        this.memberId = doc.getString("member_id");
    }
    
    public Document toDocument() {
        Document doc = new Document();
        doc.append("username", username);
        doc.append("password", password);
        doc.append("role", role);
        if (memberId != null) doc.append("member_id", memberId);
        return doc;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }
}