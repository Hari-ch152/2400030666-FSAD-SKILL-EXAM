package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Delivery.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Insert record using persistent object
        Delivery d = new Delivery(1, "Laptop Delivery", new Date(), "Delivered");
        session.save(d);

        tx.commit();
        System.out.println("Record Inserted");

        // Delete record using HQL with positional parameter
        Transaction tx2 = session.beginTransaction();

        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1, 1);
        int result = q.executeUpdate();

        tx2.commit();
        System.out.println("Deleted Records: " + result);

        session.close();
        factory.close();
    }
}
