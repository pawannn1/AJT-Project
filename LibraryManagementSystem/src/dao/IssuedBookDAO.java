package dao;

import models.IssuedBook;
import models.Book;
import models.Member;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IssuedBookDAO {
    private BookDAO bookDAO = new BookDAO();
    private MemberDAO memberDAO = new MemberDAO();
    
    public boolean issueBook(IssuedBook issuedBook) throws SQLException {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Check if book is available
            Book book = bookDAO.getBook(issuedBook.getBookId());
            if (book.getQuantity() <= 0) {
                return false;
            }
            
            // Update book quantity
            bookDAO.updateQuantity(issuedBook.getBookId(), -1);
            
            // Insert issue record
            String sql = "INSERT INTO issued_books (book_id, member_id, issue_date) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, issuedBook.getBookId());
                stmt.setInt(2, issuedBook.getMemberId());
                stmt.setDate(3, new java.sql.Date(issuedBook.getIssueDate().getTime()));
                
                boolean result = stmt.executeUpdate() > 0;
                conn.commit();
                return result;
            }
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public boolean returnBook(int issuedBookId) throws SQLException {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Get the issued book record
            IssuedBook issuedBook = getIssuedBook(issuedBookId);
            if (issuedBook == null || issuedBook.getReturnDate() != null) {
                return false;
            }
            
            // Update book quantity
            bookDAO.updateQuantity(issuedBook.getBookId(), 1);
            
            // Update return date
            String sql = "UPDATE issued_books SET return_date = ? WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setDate(1, new java.sql.Date(new java.util.Date().getTime()));
                stmt.setInt(2, issuedBookId);
                
                boolean result = stmt.executeUpdate() > 0;
                conn.commit();
                return result;
            }
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public IssuedBook getIssuedBook(int id) throws SQLException {
        String sql = "SELECT * FROM issued_books WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractIssuedBookFromResultSet(rs);
            }
        }
        return null;
    }
    
    public List<IssuedBook> getAllIssuedBooks() throws SQLException {
        List<IssuedBook> issuedBooks = new ArrayList<>();
        String sql = "SELECT * FROM issued_books";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                issuedBooks.add(extractIssuedBookFromResultSet(rs));
            }
        }
        return issuedBooks;
    }
    
    private IssuedBook extractIssuedBookFromResultSet(ResultSet rs) throws SQLException {
        IssuedBook issuedBook = new IssuedBook();
        issuedBook.setId(rs.getInt("id"));
        issuedBook.setBookId(rs.getInt("book_id"));
        issuedBook.setMemberId(rs.getInt("member_id"));
        issuedBook.setIssueDate(rs.getDate("issue_date"));
        issuedBook.setReturnDate(rs.getDate("return_date"));
        
        // Load associated book and member
        issuedBook.setBook(bookDAO.getBook(issuedBook.getBookId()));
        issuedBook.setMember(memberDAO.getMember(issuedBook.getMemberId()));
        
        return issuedBook;
    }
    
    public List<IssuedBook> getCurrentlyIssuedBooks() throws SQLException {
        List<IssuedBook> issuedBooks = new ArrayList<>();
        String sql = "SELECT * FROM issued_books WHERE return_date IS NULL";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                issuedBooks.add(extractIssuedBookFromResultSet(rs));
            }
        }
        return issuedBooks;
    }
}