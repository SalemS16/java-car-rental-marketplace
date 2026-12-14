
package CarRentalSystem.Session;

public class SessionManager {

    private static String customerId;
    private static String customerName;
    private static String username;
    private static String email;
    private static String role;

    // ===== SET SESSION =====

    public static void startSession(String id,
                                    String name,
                                    String user,
                                    String mail,
                                    String userRole) {

        customerId = id;
        customerName = name;
        username = user;
        email = mail;
        role = userRole;
    }

    // Backward compatibility with existing 4-parameter calls
    public static void startSession(String id,
                                    String name,
                                    String user,
                                    String mail) {

        startSession(id, name, user, mail, "CUSTOMER");
    }

    // ===== CLEAR SESSION =====

    public static void clearSession() {

        customerId = null;
        customerName = null;
        username = null;
        email = null;
        role = null;
    }

    // ===== GETTERS =====

    public static String getCustomerId() {
        return customerId;
    }

    public static String getCustomerName() {
        return customerName;
    }

    public static String getUsername() {
        return username;
    }

    public static String getEmail() {
        return email;
    }

    public static String getRole() {
        return role;
    }
}
