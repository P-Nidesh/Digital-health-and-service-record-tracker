import backend.dao.AdminDAO;

public class TestServiceRecord {
    public static void main(String[] args) {
        System.out.println("Testing addServiceRecord...");
        boolean success = AdminDAO.addServiceRecord("P122", "Test Service", 500.0, "Paid");
        if (success) {
            System.out.println("Success!");
        } else {
            System.out.println("Failed! Check the stack trace above if any.");
        }
    }
}
