package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        // Configuration and SessionFactory
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();

        // --- I. INSERT OPERATION ---
        Session insertSession = sf.openSession();
        Transaction insertTx = insertSession.beginTransaction();

        Vehicle v1 = new Vehicle();
        v1.setName("Tesla Model 3");
        v1.setDescription("Electric Sedan - Long Range");
        v1.setDate(new Date());
        v1.setStatus("Pending");

        insertSession.persist(v1); // Record becomes Persistent
        insertTx.commit();
        System.out.println("Record Inserted Successfully! Generated ID: " + v1.getId());
        insertSession.close();

        // --- II. UPDATE OPERATION ---
        Session updateSession = sf.openSession();
        Transaction updateTx = updateSession.beginTransaction();

        // Fetch the object by ID (ID is from the insert above)
        int searchId = v1.getId(); 
        Vehicle persistentVehicle = updateSession.get(Vehicle.class, searchId);

        if (persistentVehicle != null) {
            System.out.println("Updating Vehicle ID: " + searchId);
            
            // Updating Name and Status as per requirement
            persistentVehicle.setName("Tesla Model 3 Performance");
            persistentVehicle.setStatus("Active/Dispatched");

            updateSession.merge(persistentVehicle); // Sync changes to DB
            updateTx.commit();
            System.out.println("Record Updated Successfully!");
        } else {
            System.out.println("Vehicle with ID " + searchId + " not found.");
        }

        updateSession.close();
        sf.close();
    }
}