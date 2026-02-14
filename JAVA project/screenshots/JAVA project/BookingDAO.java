
import java.sql.*;

public class BookingDAO {

    public static void bookRide(int userId, String start,
                                String dest, double distance, double fare) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO booking(user_id, start_location, destination, distance, fare) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, start);
            ps.setString(3, dest);
            ps.setDouble(4, distance);
            ps.setDouble(5, fare);

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
