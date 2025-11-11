package servlets;

import dao.IssuedBookDAO;
import models.IssuedBook;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;

@WebServlet("/issue/*")
public class IssueBookServlet extends HttpServlet {
    private IssuedBookDAO issuedBookDAO = new IssuedBookDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Show issue form
                request.getRequestDispatcher("/issue.jsp").forward(request, response);
            } else if (pathInfo.equals("/return")) {
                // Show return form
                request.getRequestDispatcher("/return.jsp").forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException("Error in IssueBookServlet", e);
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Issue a book
                int bookId = Integer.parseInt(request.getParameter("bookId"));
                int memberId = Integer.parseInt(request.getParameter("memberId"));
                
                IssuedBook issuedBook = new IssuedBook(bookId, memberId, new Date());
                boolean success = issuedBookDAO.issueBook(issuedBook);
                
                if (success) {
                    request.setAttribute("message", "Book issued successfully!");
                } else {
                    request.setAttribute("error", "Book is not available for issue.");
                }
                request.getRequestDispatcher("/issue.jsp").forward(request, response);
                
            } else if (pathInfo.equals("/return")) {
                // Return a book
                int issuedBookId = Integer.parseInt(request.getParameter("issuedBookId"));
                boolean success = issuedBookDAO.returnBook(issuedBookId);
                
                if (success) {
                    request.setAttribute("message", "Book returned successfully!");
                } else {
                    request.setAttribute("error", "Error returning book.");
                }
                request.getRequestDispatcher("/return.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}