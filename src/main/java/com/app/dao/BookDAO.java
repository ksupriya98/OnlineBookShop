package com.app.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.app.model.Book;
import com.app.util.HibernateUtil;

public class BookDAO {

    public void saveBook(Book book) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(book);
            tx.commit();
        }
    }

    public Book getBook(int id) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.get(Book.class, id);
        }
    }

    public void updateBook(Book book) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(book);
            tx.commit();
        }
    }

    @SuppressWarnings("unchecked")
    public List<Book> getAllBooks() {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.createQuery("from Book", Book.class).list();
        }
    }

    public int getTotalBooks() {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            Long count = session.createQuery("select count(b) from Book b", Long.class)
                    .uniqueResult();
            return count == null ? 0 : count.intValue();
        }
    }
}
