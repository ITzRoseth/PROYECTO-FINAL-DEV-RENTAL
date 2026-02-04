package com.dev_v3.Config.Controller.MongoConecction;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnection {
    private static MongoDatabase database;

    private static final String URI = "mongodb+srv://jerezambrano57_db_user:Jeremy252615@cluster0.6keshbi.mongodb.net/?appName=Cluster0";

    private MongoDBConnection() {}

    public static MongoDatabase getDatabase() {
        if (database == null) {
            try {
                MongoClient mongoClient = MongoClients.create(URI);
                database = mongoClient.getDatabase("DevRentalDB");
            } catch (Exception e) {
                System.err.println("Error de conexión: " + e.getMessage());
            }
        }
        return database;
    }
}