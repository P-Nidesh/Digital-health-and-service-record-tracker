public class TestDB {
    public static void main(String[] args) {
        System.out.println("Testing DB Connection...");
        try {
            java.sql.Connection conn = backend.dao.DBConnection.getConnection();
            if (conn == null) {
                System.out.println("Connection is NULL! There was likely an exception.");
            } else {
                System.out.println("Connection OK.");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
