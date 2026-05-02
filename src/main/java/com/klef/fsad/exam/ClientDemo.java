package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    private static SessionFactory factory;

    public static void main(String[] args) {
        // Build SessionFactory
        factory = new Configuration().configure("hibernate.cfg.xml")
                      .addAnnotatedClass(CustomerAccount.class)
                      .buildSessionFactory();

        // I. Insert a new record
        insertRecord();

        // II. Update Name or Status based on ID
        updateRecord(1, "Updated Name", "Active");

        factory.close();
    }

    // I. Insert a new record into the database
    public static void insertRecord() {
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            CustomerAccount account = new CustomerAccount("John Doe", "Pending");
            session.save(account);

            tx.commit();
            System.out.println("Record inserted successfully: " + account);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // II. Update Name or Status based on ID
    public static void updateRecord(int id, String newName, String newStatus) {
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            CustomerAccount account = session.get(CustomerAccount.class, id);
            if (account != null) {
                account.setName(newName);
                account.setStatus(newStatus);
                session.update(account);
                tx.commit();
                System.out.println("Record updated successfully: " + account);
            } else {
                System.out.println("No record found with ID: " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
