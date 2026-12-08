package concurrencia;

import java.sql.*;

public class BD {
    public void conectarseBD (String url, String usr, String pass) throws SQLException {
        String sql = "SELECT id_ieducat FROM alumnes";

        try (Connection con = DriverManager.getConnection(url, usr, pass);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            Thread.sleep(3000);

            while (rs.next()) {
                int id_ieducat = rs.getInt("id_ieducat");
                System.out.println(id_ieducat);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
