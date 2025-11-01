import java.sql.*;
import java.util.Scanner;

public class CrimeDAO {
    private Connection con;

    public CrimeDAO() {
        con = DBConnection.getConnection();
    }

    public boolean login(String username, String password) {
        try {
            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
            return false;
        }
    }

    public void addCriminal(Scanner sc) {
        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Crime Type: ");
            String crime = sc.nextLine();
            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            String query = "INSERT INTO criminals(name, age, crime_type, address) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, crime);
            ps.setString(4, address);
            ps.executeUpdate();
            System.out.println("✅ Criminal added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding record: " + e.getMessage());
        }
    }

    public void viewCriminals() {
        try {
            String query = "SELECT * FROM criminals";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Criminal Records ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Crime Type: " + rs.getString("crime_type"));
                System.out.println("Address: " + rs.getString("address"));
                System.out.println("--------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Error viewing records: " + e.getMessage());
        }
    }

    public void updateCriminal(Scanner sc) {
        try {
            System.out.print("Enter Criminal ID to Update: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Enter New Address: ");
            String address = sc.nextLine();

            String query = "UPDATE criminals SET address=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, address);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Record updated successfully!");
            else
                System.out.println("Criminal ID not found.");
        } catch (Exception e) {
            System.out.println("Error updating record: " + e.getMessage());
        }
    }

    public void deleteCriminal(Scanner sc) {
        try {
            System.out.print("Enter Criminal ID to Delete: ");
            int id = Integer.parseInt(sc.nextLine());

            String query = "DELETE FROM criminals WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Record deleted successfully!");
            else
                System.out.println("Criminal ID not found.");
        } catch (Exception e) {
            System.out.println("Error deleting record: " + e.getMessage());
        }
    }

    public void searchCriminal(Scanner sc) {
        try {
            System.out.print("Enter Criminal Name to Search: ");
            String name = sc.nextLine();

            String query = "SELECT * FROM criminals WHERE name LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Search Results ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Crime Type: " + rs.getString("crime_type"));
                System.out.println("Address: " + rs.getString("address"));
                System.out.println("----------------------");
            }
        } catch (SQLException e) {
            System.out.println("Error searching record: " + e.getMessage());
        }
    }
}
