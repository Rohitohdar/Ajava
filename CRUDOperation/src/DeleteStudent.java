
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteStudent {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM learner WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);

            ps.executeUpdate();
            System.out.println("Record Deleted Successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
