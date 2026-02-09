import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertStudent {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO learner VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);
            ps.setString(2, "Rohit");
            ps.setInt(3, 21);
            ps.setInt(4,55000);

            ps.executeUpdate();
            System.out.println("Record Inserted Successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

