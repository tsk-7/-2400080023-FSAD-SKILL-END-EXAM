package com.fsad.booking.endsem;


import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = Hibernateutil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // I. Insert records using persistent object
        Booking b1 = new Booking("John", new Date(), "Confirmed");
        Booking b2 = new Booking("Alice", new Date(), "Pending");

        session.save(b1);
        session.save(b2);

        tx.commit();

        // II. View all records using HQL (positional parameter)
        session.beginTransaction();

        Query<Booking> query = session.createQuery("from Booking where id > ?0", Booking.class);
        query.setParameter(0, 0); // positional parameter

        List<Booking> list = query.getResultList();

        for (Booking b : list) {
            System.out.println(b.getId() + " " + b.getName() + " " + b.getStatus());
        }

        session.close();
    }
}