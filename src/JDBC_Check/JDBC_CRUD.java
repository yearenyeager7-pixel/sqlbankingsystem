package JDBC_Check;

import java.sql.*;

public class JDBC_CRUD {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/encora";
        String uname = "root";
        String pass = "Uzumaki@7989";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, uname, pass);
            System.out.println("✅ Connection Established");

            // INSERT
            String insql = "INSERT INTO employee(eid, ename) VALUES (?, ?)";
            PreparedStatement insertStmt = con.prepareStatement(insql);
            insertStmt.setInt(1, 3);
            insertStmt.setString(2, "Ravi");
            insertStmt.executeUpdate();
            System.out.println("✅ Data Inserted");

            // UPDATE
            String upsql = "UPDATE employee SET ename = ? WHERE eid = ?";
            PreparedStatement updateStmt = con.prepareStatement(upsql);
            updateStmt.setString(1, "Ravi Kumar");
            updateStmt.setInt(2, 3);
            updateStmt.executeUpdate();
            System.out.println("✅ Data Updated");

            // DELETE
            String delsql = "DELETE FROM employee WHERE eid = ?";
            PreparedStatement deleteStmt = con.prepareStatement(delsql);
            deleteStmt.setInt(1, 2);
            deleteStmt.executeUpdate();
            System.out.println("✅ Data Deleted");

            // SELECT
            String selsql = "SELECT * FROM employee";
            PreparedStatement selectStmt = con.prepareStatement(selsql);
            ResultSet rs = selectStmt.executeQuery();

            System.out.println("✅ Data Retrieved:");
            while (rs.next()) {
                int id = rs.getInt("eid");
                String name = rs.getString("ename");
                System.out.println("ID: " + id + ", Name: " + name);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
