package servlets;

import dao.BookDAO;
import dao.MemberDAO;
import dao.IssuedBookDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("")
public class HomeServlet extends HttpServlet {
    private BookDAO bookDAO = new BookDAO();
    private MemberDAO memberDAO = new MemberDAO();
    private IssuedBookDAO issuedBookDAO = new IssuedBookDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Get counts for dashboard
            int totalBooks = bookDAO.getAllBooks().size();
            int totalMembers = memberDAO.getAllMembers().size();
            int issuedBooks = issuedBookDAO.getCurrentlyIssuedBooks().size();
            
            request.setAttribute("totalBooks", totalBooks);
            request.setAttribute("totalMembers", totalMembers);
            request.setAttribute("issuedBooks", issuedBooks);
            
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}