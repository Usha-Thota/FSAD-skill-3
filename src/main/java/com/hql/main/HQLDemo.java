package com.hql.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

import com.hql.entity.Product;
import com.hql.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        session.beginTransaction();

        // Insert data
        session.save(new Product("Laptop", 80000, 10, "Electronics"));
        session.save(new Product("Mouse", 1000, 50, "Electronics"));
        session.save(new Product("Chair", 5000, 20, "Furniture"));

        session.getTransaction().commit();

        // 🔹 HQL: SORT
        Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC", Product.class);
        List<Product> list = q1.list();
        System.out.println("Sorted:");
        list.forEach(System.out::println);

        // 🔹 HQL: COUNT
        Query<Long> q2 = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);
        System.out.println("Total: " + q2.uniqueResult());

        // 🔹 HQL: FILTER
        Query<Product> q3 = session.createQuery("FROM Product WHERE price > 2000", Product.class);
        q3.list().forEach(System.out::println);

        session.close();
        factory.close();
    }
}