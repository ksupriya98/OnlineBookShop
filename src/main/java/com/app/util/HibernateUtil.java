package com.app.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.model.Book;
import com.app.model.Purchase;

public class HibernateUtil {

    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure()
                .addAnnotatedClass(Book.class)
                .addAnnotatedClass(Purchase.class)
                .buildSessionFactory();
    }

    private HibernateUtil() {
    }

    public static SessionFactory getFactory() {
        return factory;
    }
}
