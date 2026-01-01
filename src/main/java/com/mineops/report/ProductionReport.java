package com.mineops.report;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.mineops.util.HibernateUtil;

public class ProductionReport {

    public static void monthlyRanking(int month, int year) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
                "select p.mineId, sum(p.tonnes) " +
                "from ProductionLog p " +
                "where month(p.logDate) = :m and year(p.logDate) = :y " +
                "group by p.mineId " +
                "order by sum(p.tonnes) desc";

        Query<Object[]> q = session.createQuery(hql, Object[].class);
        q.setParameter("m", month);
        q.setParameter("y", year);

        List<Object[]> results = q.list();

        for (Object[] row : results) {
            System.out.println("MineId: " + row[0] + 
                               " | Total Tonnes: " + row[1]);
        }

        session.close();
    }
}
