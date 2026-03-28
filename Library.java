import java.util.*;
import java.sql.*;
import java.io.*;
class Library
{
     final String url="jdbc:postgresql://localhost:5432/postgres";
    final String user="postgres";
    final String password="Postgres123";

    // ==================== ADD USER =============================
    public void addUser(String name)
    {
        try(Connection con=DriverManager.getConnection(url,user,password))
        {
            String sql="INSERT INTO users(name) VALUES(?)";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setString(1,name);
            pst.executeUpdate();
            System.out.println("User Added SuccessFully");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    // ====================== ADD BOOK ========================

    public void addBook(String name)
    {
        try(Connection con=DriverManager.getConnection(url, user, password))
        {
            String sql="INSERT INTO books(name) VALUES(?)";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setString(1,name);
            pst.executeUpdate();
            System.out.println("Book Added SuccessFully");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    // ================== VIEW BOOKS WITH USER ==================
    public List<Book> getAllBooks()
    {
        List<Book> list=new ArrayList<>();
        try(Connection con=DriverManager.getConnection(url, user, password))
        {
            String sql="SELECT b.id, b.name, b.is_issued, u.name AS user_name FROM books b LEFT JOIN users u ON b.user_id=u.id ORDER BY b.id";
            PreparedStatement pst=con.prepareStatement(sql);
            ResultSet rs=pst.executeQuery();
            while(rs.next())
            {
                Book b=new Book(rs.getInt("id"), rs.getString("name"),rs.getBoolean("is_issued"),rs.getString("user_name"));
                list.add(b);
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        return list;
    }

    // ==================== ISSUE BOOK TO USER =====================
    public void issueBook(int bookid, int userid)
    {
        try(Connection con=DriverManager.getConnection(url, user, password))
        {
            String sql="UPDATE books SET is_issued=true, user_id=? WHERE id=?";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1,userid);
            pst.setInt(2,bookid);
            int rows=pst.executeUpdate();
            System.out.println(rows>0?"Book issued":"Book not Found");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    // ========================== RETURN BOOK =============================
    
    public void returnBook(int id)
    {
        try(Connection con=DriverManager.getConnection(url, user, password))
        {
            String sql="UPDATE books SET is_issued=false , user_id=null WHERE id=?";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1,id);
            int rows=pst.executeUpdate();
            System.out.println(rows>0?"Book returned":"Book Not Found");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
    // ================== DELETE BOOK =====================
    public void deleteBook(int id)
    {
        try(Connection con=DriverManager.getConnection(url, user, password))
        {
            String sql="DELETE FROM books WHERE id=?";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1, id);
            int rows=pst.executeUpdate();
            System.out.println(rows>0?"Book deleted fromt the list":"Book Not Found");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
    // ====================== DELETE USER ===========================
    public void deleteUser(int id)
    {
        try(Connection con=DriverManager.getConnection(url, user, password))
        {
            String sql="DELETE FROM users WHERE id=?";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1,id);
            int rows=pst.executeUpdate();
            System.out.println(rows>0?"User deleted ?":"User Not Found");

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    // ==================== VIEW USER + ISSUED BOOK ======================
     public void viewUserwithBooks()
     {
        try(Connection con=DriverManager.getConnection(url, user, password))
     {
        String sql="""
                SELECT u.id, u.name, b.b_name AS book_name FROM users u LEFT JOIN books b ON u.id=b.user_id ORDER BY u.id
                """;
        PreparedStatement pst=con.prepareStatement(sql);
        ResultSet rst=pst.executeQuery();
        while(rst.next())
        {
            System.out.println(rst.getInt("id") + " | " + rst.getString("name") + " | Book: " + rst.getString("book_name"));
        }             
     }
     catch(Exception e)
     {
        System.out.println(e.getMessage());
     }
     }
}

    