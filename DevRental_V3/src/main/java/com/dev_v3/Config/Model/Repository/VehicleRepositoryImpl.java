package com.dev_v3.Config.Model.Repository;

import com.dev_v3.Config.Controller.MongoConecction.MongoDBConnection;
import com.dev_v3.Config.Model.Entities.Vehicle;
import com.dev_v3.Config.Controller.MongoConecction.MongoDBConnection;
import com.dev_v3.Config.Model.Entities.Vehicle;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class VehicleRepositoryImpl implements IVehicleRepository {
    private final MongoCollection<Document> collection;

    public void saveCustom(Document doc) {
        collection.insertOne(doc);
    }

    public VehicleRepositoryImpl() {
        this.collection = MongoDBConnection.getDatabase().getCollection("vehicles");
    }

    @Override
    public void save(Vehicle v) {
        Document doc = new Document("plate", v.getPlate())
                .append("brand", v.getBrand())
                .append("type", v.getType());
        collection.insertOne(doc);
    }

    @Override
    public List<String> findAll() {
        List<String> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(doc.getString("plate") + " - " + doc.getString("brand") + " (" + doc.getString("type") + ")");
        }
        return list;
    }
}