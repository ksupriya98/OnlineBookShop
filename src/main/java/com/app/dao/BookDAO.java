package com.app.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.app.model.Book;
import com.app.util.HibernateUtil;

public class BookDAO {

    public void saveBook(Book book) {
        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(book);

        tx.commit();
        session.close();
    }

    public Book getBook(int id) {
        Session session = HibernateUtil.getFactory().openSession();
        return session.get(Book.class, id);
    }

    public void updateBook(Book book) {
        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(book);

        tx.commit();
        session.close();
    }
}