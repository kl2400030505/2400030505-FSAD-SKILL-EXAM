package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Shipment s = new Shipment();
        s.setId(1);
        s.setName("Electronics");
        s.setDate(new Date());
        s.setStatus("Shipped");
        s.setDestination("Hyderabad");

        session.save(s);

        tx.commit();
        System.out.println("Shipment Inserted");

        session.beginTransaction();

        Query q = session.createQuery("delete from Shipment where id=:sid");
        q.setParameter("sid",1);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Deleted Records : "+result);

        session.close();
    }
}