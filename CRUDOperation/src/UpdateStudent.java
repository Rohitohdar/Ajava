
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateStudent {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE learner SET age=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 22);
            ps.setInt(2, 1);

            ps.executeUpdate();
            System.out.println("Record Updated Successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
