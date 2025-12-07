package com.mycompany.booking_lapangan1.repository;

import com.mycompany.booking_lapangan1.model.Lapangan;
import com.mycompany.booking_lapangan1.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class LapanganRepository {
    
    public void save(Lapangan l) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(l); // GANTI dari saveOrUpdate ke save
        tx.commit();
        s.close();
    }
    
    // METHOD BARU: UPDATE
    public void update(Lapangan l) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.update(l); // Gunakan update untuk data yang sudah ada
        tx.commit();
        s.close();
    }

    public List<Lapangan> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Lapangan> list = s.createQuery("FROM Lapangan", Lapangan.class).list();
        s.close();
        return list;
    }

    public void delete(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Lapangan l = s.get(Lapangan.class, id);
        if (l != null) s.delete(l);
        tx.commit();
        s.close();
    }
}