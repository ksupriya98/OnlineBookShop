package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.app.dao.BookDAO;
import com.app.model.Book;
import com.app.model.Purchase;
import com.app.util.HibernateUtil;

/**
 * Servlet implementation class CustomerServlet
 */
@WebServlet("/customerServlets")
public class CustomerServlets extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CustomerServlets() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		 int bookId = Integer.parseInt(request.getParameter("bookId"));
	        int quantity = Integer.parseInt(request.getParameter("quantity"));

	        // LIMIT CHECK
	        if (quantity > 2) {
	            response.getWriter().write("You can only purchase 2 books!");
	            return;
	        }

	        BookDAO dao = new BookDAO();
	        Book book = dao.getBook(bookId);

	        if (book.getCopies() >= quantity) {

	            book.setCopies(book.getCopies() - quantity);
	            dao.updateBook(book);

	            // DATE & TIME using Calendar
	            java.util.Calendar cal = java.util.Calendar.getInstance();
	            java.util.Date date = cal.getTime();

	            Purchase purchase = new Purchase();
	            purchase.setBook_id(bookId);
	            purchase.setPurchase_date(date);

	            Session session = HibernateUtil.getFactory().openSession();
	            Transaction tx = session.beginTransaction();

	            session.save(purchase);

	            tx.commit();
	            session.close();

	            response.sendRedirect("success.jsp");

	        } else {
	            response.getWriter().write("Not enough copies available!");
	        }
	}

}