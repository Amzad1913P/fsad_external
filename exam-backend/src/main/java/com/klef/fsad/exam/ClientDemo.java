package com.klef.fsad.exam;

import java.util.Date;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        
        Hospital h = new Hospital();
        h.setName("KLEF General Hospital2");
        h.setDescription("Multi-specialty hospital in Vijayawada");
        h.setDate(new Date());
        h.setStatus("Active");

        Session s1 = sf.openSession();
        Transaction t = s1.beginTransaction();
        int id = (int) s1.save(h);
        t.commit();
        s1.close();
        System.out.println("Inserted! ID = " + id);

        
        Session s2 = sf.openSession();
        Hospital result = s2.get(Hospital.class, id);
        System.out.println("ID: " + result.getId());
        System.out.println("Name: " + result.getName());
        System.out.println("Description: " + result.getDescription());
        System.out.println("Date: " + result.getDate());
        System.out.println("Status: " + result.getStatus());
        s2.close();

        sf.close();
    }
}
