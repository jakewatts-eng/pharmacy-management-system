package backend;

/**
 *
 * @author Jake Watts
 */
public class AuthManager {
    public static Staff authenticate(String username, char[] password)
    {
        Staff staff = StaffManager.getStaffByUsername(username);
        if (staff == null) {
            return null;
        }
        
        String enteredPassword = new String(password);
        if (!enteredPassword.equals(staff.getPassword())) {
            return null;
        }
        
        return staff;
    }
}
