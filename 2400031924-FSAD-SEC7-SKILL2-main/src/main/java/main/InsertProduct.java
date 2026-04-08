package main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import entity.Product;
import util.HibernateUtil;

public class InsertProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setDescription("Electronics");
        p1.setPrice(50000);
        p1.setQuantity(5);

        Product p2 = new Product();
        p2.setName("Phone");
        p2.setDescription("Electronics");
        p2.setPrice(20000);
        p2.setQuantity(10);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully!");
    }
}