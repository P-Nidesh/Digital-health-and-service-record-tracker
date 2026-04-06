import backend.dao.DBConnection;
import java.sql.Connection;
import java.sql.Statement;

public class UpdateSchema {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Connection failed.");
                return;
            }
            try (Statement stmt = conn.createStatement()) {
                String[] dropPatients = {
                    "ALTER TABLE patients DROP COLUMN emergency_name",
                    "ALTER TABLE patients DROP COLUMN emergency_phone",
                    "ALTER TABLE patients DROP COLUMN allergies",
                    "ALTER TABLE patients DROP COLUMN chronic_conditions",
                    "ALTER TABLE patients DROP COLUMN address"
                };
                for (String q : dropPatients) {
                    try {
                        stmt.execute(q);
                        System.out.println("Executed: " + q);
                    } catch (Exception e) {
                        System.out.println("Skipped (probably already dropped): " + e.getMessage());
                    }
                }
                
                String[] dropAppointments = {
                    "ALTER TABLE appointments DROP COLUMN appointment_id",
                    "ALTER TABLE appointments DROP COLUMN appointment_time",
                    "ALTER TABLE appointments DROP COLUMN reason_for_visit",
                    "ALTER TABLE appointments DROP COLUMN symptoms"
                };
                 for (String q : dropAppointments) {
                    try {
                        stmt.execute(q);
                        System.out.println("Executed: " + q);
                    } catch (Exception e) {
                        System.out.println("Skipped (probably already dropped): " + e.getMessage());
                    }
                }

                try {
                    stmt.execute("DROP SEQUENCE appointment_seq");
                    System.out.println("Dropped appointment_seq");
                } catch(Exception e) { }
            }
            System.out.println("Schema rollback complete!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
