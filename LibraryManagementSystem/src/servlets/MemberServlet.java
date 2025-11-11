package servlets;

import dao.MemberDAO;
import models.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/members/*")
public class MemberServlet extends HttpServlet {
    private MemberDAO memberDAO = new MemberDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // List all members
                List<Member> members = memberDAO.getAllMembers();
                request.setAttribute("members", members);
                request.getRequestDispatcher("/members.jsp").forward(request, response);
            } else if (pathInfo.equals("/edit")) {
                // Show edit form
                int id = Integer.parseInt(request.getParameter("id"));
                Member member = memberDAO.getMember(id);
                request.setAttribute("member", member);
                request.getRequestDispatcher("/edit-member.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Add new member
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String phone = request.getParameter("phone");
                
                Member member = new Member(name, email, phone);
                memberDAO.addMember(member);
            } else if (pathInfo.equals("/update")) {
                // Update existing member
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String phone = request.getParameter("phone");
                
                Member member = new Member(id, name, email, phone);
                memberDAO.updateMember(member);
            } else if (pathInfo.equals("/delete")) {
                // Delete member
                int id = Integer.parseInt(request.getParameter("id"));
                memberDAO.deleteMember(id);
            }
            
            response.sendRedirect(request.getContextPath() + "/members");
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}