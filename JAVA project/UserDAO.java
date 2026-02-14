import java.sql.*;

public class UserDAO {

    public static void register(String name, String phone, String password) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(name, phone, password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, password);

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int login(String phone, String password) {

        int userId = -1;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT id FROM users WHERE phone=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                userId = rs.getInt("id");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return userId;
    }
}
