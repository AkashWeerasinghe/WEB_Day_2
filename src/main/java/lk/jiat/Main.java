package lk.jiat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        System.out.println("DB demo");

        // SELECT example
        String selectSql = "SELECT id, username FROM user WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = DBUtil.prepare(conn, selectSql)) {

            ps.setInt(1, 1);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println("User: " + rs.getInt("id") + " - " + rs.getString("username"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // UPDATE example
        String updateSql = "UPDATE user SET username = ? WHERE id = ?";
        try {
            int rows = DBUtil.executeUpdate(updateSql, ps -> {
                ps.setString(1, "student_1");
                ps.setInt(2, 1);
            });
            System.out.println("Rows updated: " + rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}