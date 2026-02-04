package com.dev_v3.Config.Model.Repository;

import com.dev_v3.Config.Model.Entities.Vehicle;
import com.dev_v3.Config.Controller.MongoConecction.MongoDBConnection;
import com.dev_v3.Config.Model.Entities.Vehicle;
import com.dev_v3.Config.Controller.MongoConecction.MongoDBConnection;
import com.dev_v3.Config.Model.Entities.Vehicle;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;
import java.util.List;

public interface IVehicleRepository {
    void save(Vehicle vehicle);
    List<String> findAll(); //

}
