package com.app.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import com.app.dao.BookDAO;
import com.app.dao.PurchaseDAO;
import com.app.model.Book;
import com.app.model.Purchase;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = { "/purchase", "/customer" })
public class CustomerServlets extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final int MAX_PURCHASE_QUANTITY = 2;

    private final BookDAO bookDAO = new BookDAO();
    private final PurchaseDAO purchaseDAO = new PurchaseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("books", bookDAO.getAllBooks());
        request.getRequestDispatcher("/customer.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String bookIdParam = request.getParameter("bookId");
        String quantityParam = request.getParameter("quantity");

        if (bookIdParam == null || bookIdParam.isBlank()
                || quantityParam == null || quantityParam.isBlank()) {
            forwardWithMessage(request, response, "Book ID and quantity are required.");
            return;
        }

        int bookId = Integer.parseInt(bookIdParam);
        int quantity = Integer.parseInt(quantityParam);

        if (quantity < 1 || quantity > MAX_PURCHASE_QUANTITY) {
            forwardWithMessage(request, response,
                    "You can only purchase between 1 and " + MAX_PURCHASE_QUANTITY + " books.");
            return;
        }

        Book book = bookDAO.getBook(bookId);
        if (book == null) {
            forwardWithMessage(request, response, "Book not found.");
            return;
        }

        if (book.getCopies() < quantity) {
            forwardWithMessage(request, response, "Not enough copies available in the library.");
            return;
        }

        book.setCopies(book.getCopies() - quantity);
        bookDAO.updateBook(book);

        Calendar cal = Calendar.getInstance();
        Date purchaseDate = cal.getTime();

        Purchase purchase = new Purchase();
        purchase.setBook_id(bookId);
        purchase.setPurchase_date(purchaseDate);
        purchaseDAO.savePurchase(purchase);

        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        request.setAttribute("bookName", book.getName());
        request.setAttribute("quantity", quantity);
        request.setAttribute("purchaseDate", formatter.format(purchaseDate));
        request.setAttribute("remainingCopies", book.getCopies());
        request.getRequestDispatcher("/success.jsp").forward(request, response);
    }

    private void forwardWithMessage(HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        request.setAttribute("books", bookDAO.getAllBooks());
        request.setAttribute("errorMsg", message);
        request.getRequestDispatcher("/customer.jsp").forward(request, response);
    }
}
