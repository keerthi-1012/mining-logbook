package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mineops.util.HibernateUtil;
import com.mining.logbook.entity.MineSite;

public class MineSiteDao {

    public void save(MineSite mine) {

        Session session = null;
        Transaction tx = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            session.persist(mine);
            tx.commit();
            System.out.println("Mine added successfully");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }
    }
}
