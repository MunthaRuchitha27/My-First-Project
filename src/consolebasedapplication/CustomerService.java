package consolebasedapplication;

import java.sql.*;

public class CustomerService implements CustomerOperations {

    @Override
    public void register(String name, String email, String password) {

        String query = "INSERT INTO customer(name,email,password) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();
            System.out.println("Customer Registered");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean login(String email, String password) {

        String query = "SELECT * FROM customer WHERE email=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}