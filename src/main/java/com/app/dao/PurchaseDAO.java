package com.app.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.app.model.Purchase;
import com.app.util.HibernateUtil;

public class PurchaseDAO {

    public void savePurchase(Purchase purchase) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(purchase);
            tx.commit();
        }
    }
}
