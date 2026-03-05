package com.inventory.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            // Load data once
            ProductDataLoader.loadSampleProducts(session);

            // Sorting
            String hql = "FROM Product p ORDER BY p.price ASC";
            Query<Product> query = session.createQuery(hql, Product.class);
            List<Product> list = query.list();

            System.out.println("\nProducts sorted by price:");
            for(Product p : list) {
                System.out.println(p);
            }

            // Pagination
            Query<Product> pageQuery = session.createQuery("FROM Product", Product.class);
            pageQuery.setFirstResult(0);
            pageQuery.setMaxResults(3);

            System.out.println("\nFirst 3 products:");
            for(Product p : pageQuery.list()) {
                System.out.println(p);
            }

            // Aggregate
            Query<Long> countQuery =
                    session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);

            System.out.println("\nTotal Products: " + countQuery.uniqueResult());

        } finally {

            session.close();
            factory.close();
        }
    }
}