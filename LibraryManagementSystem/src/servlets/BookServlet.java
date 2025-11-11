package servlets;

import dao.BookDAO;
import models.Book;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/books/*")
public class BookServlet extends HttpServlet {
    private BookDAO bookDAO = new BookDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // List all books
                List<Book> books = bookDAO.getAllBooks();
                request.setAttribute("books", books);
                request.getRequestDispatcher("/books.jsp").forward(request, response);
            } else if (pathInfo.equals("/edit")) {
                // Show edit form
                int id = Integer.parseInt(request.getParameter("id"));
                Book book = bookDAO.getBook(id);
                request.setAttribute("book", book);
                request.getRequestDispatcher("/edit-book.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Add new book
                String title = request.getParameter("title");
                String author = request.getParameter("author");
                String publisher = request.getParameter("publisher");
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                
                Book book = new Book(title, author, publisher, quantity);
                bookDAO.addBook(book);
            } else if (pathInfo.equals("/update")) {
                // Update existing book
                int id = Integer.parseInt(request.getParameter("id"));
                String title = request.getParameter("title");
                String author = request.getParameter("author");
                String publisher = request.getParameter("publisher");
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                
                Book book = new Book(id, title, author, publisher, quantity);
                bookDAO.updateBook(book);
            } else if (pathInfo.equals("/delete")) {
                // Delete book
                int id = Integer.parseInt(request.getParameter("id"));
                bookDAO.deleteBook(id);
            }
            
            response.sendRedirect(request.getContextPath() + "/books");
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}