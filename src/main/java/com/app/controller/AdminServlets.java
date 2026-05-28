package com.app.controller;

import java.io.IOException;

import com.app.dao.BookDAO;
import com.app.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = { "/addBook", "/admin" })
public class AdminServlets extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final BookDAO bookDAO = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("books", bookDAO.getAllBooks());
        request.setAttribute("totalBooks", bookDAO.getTotalBooks());
        request.getRequestDispatcher("/admin.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String author = request.getParameter("author");
        String copiesParam = request.getParameter("copies");

        if (name == null || name.isBlank() || author == null || author.isBlank()
                || copiesParam == null || copiesParam.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/admin?msg=All+fields+are+required");
            return;
        }

        int copies = Integer.parseInt(copiesParam);
        if (copies < 0) {
            response.sendRedirect(request.getContextPath() + "/admin?msg=Copies+cannot+be+negative");
            return;
        }

        Book book = new Book();
        book.setName(name.trim());
        book.setAuthor(author.trim());
        book.setCopies(copies);

        bookDAO.saveBook(book);
        response.sendRedirect(request.getContextPath() + "/admin");
    }
}
