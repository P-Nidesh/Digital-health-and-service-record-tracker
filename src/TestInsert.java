import backend.dao.PatientDAO;

public class TestInsert {
    public static void main(String[] args) {
        System.out.println("Testing Patient Insert...");
        try {
            String id = PatientDAO.registerPatient("Test Patient", "1234567890", 25, "A+", "Male", "password");
            if (id == null) {
                System.out.println("Returned NULL. Check the stack trace above.");
            } else {
                System.out.println("Insert successful! ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
