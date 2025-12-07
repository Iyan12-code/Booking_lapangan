package com.mycompany.booking_lapangan1.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    
    private static final SessionFactory sessionFactory;
    
    static {
    try {
        System.out.println("Loading Hibernate configuration...");
        sessionFactory = new Configuration().configure().buildSessionFactory();
        System.out.println("Hibernate SessionFactory created successfully!");
    } catch (Throwable ex) {
        System.err.println("Initial SessionFactory creation failed.");
        ex.printStackTrace(); // WAJIB!!
        throw new ExceptionInInitializerError(ex);
    }
}
    
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
