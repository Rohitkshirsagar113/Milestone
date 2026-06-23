package DemoMaven.DemoMaven;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
 
public class Workers {
    public static void main(String[] args) {
 
        String url = "jdbc:mysql://localhost:3306/world";
        String user = "root";
        String pass = "12345678";
 
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
 
            Connection con = DriverManager.getConnection(url, user, pass);
 
            String query = "INSERT INTO workers (id, name, age) VALUES (?, ?, ?)";
 
            PreparedStatement ps = con.prepareStatement(query);
 
           
            
            ps.setInt(1, 1);
            ps.setString(2, "Akshay");
            ps.setInt(3, 30000);
            ps.executeUpdate();
            
            ps.setInt(1, 2);
            ps.setString(2, "Kumar");
            ps.setInt(3, 25000);
            ps.executeUpdate();
 
            ps.setInt(1, 3);
            ps.setString(2, "haha");
            ps.setInt(3, 20000);
            
            ps.executeUpdate();
 
            System.out.println("Data inserted successfully");
 
            ps.close();
            con.close();
 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}