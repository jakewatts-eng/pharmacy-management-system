package backend;

/**
 *
 * @author Jake Watts
 */
public class Staff {
    private int staffID;
    private String firstName;
    private String lastName;
    private String role;
    private String username;
    private String password;

    public Staff(String firstName, String lastName, String role, String username, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        setRole(role);
        this.username = username;
        this.password = password;
    }

    public Staff(int staffID, String firstName, String lastName, String role, String username, String password) {
        this.staffID = staffID;
        this.firstName = firstName;
        this.lastName = lastName;
        setRole(role);
        this.username = username;
        this.password = password;
    }

    public String getRole() {
        return role;
    }
    
    public void setRole(String role){
        if (role.equalsIgnoreCase("Pharmacist")
            ||role.equalsIgnoreCase("Pharmacy Assistant")
            ||role.equalsIgnoreCase("Stock Clerk")
            ||role.equalsIgnoreCase("Manager")) {
            this.role = role;
        }else{
            System.out.println("Invalid role: "+role);
        }
    }

    public int getStaffID() {
        return staffID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public boolean hasRole(String roleToCheck){
        return this.role.equalsIgnoreCase(roleToCheck);
    }

    @Override
    public String toString() {
        String hashPassword = "";
        for (int i = 0; i < password.length(); i++) {
            hashPassword += "*";
        }
        return "Staff{" + "staffID=" + staffID + ", firstName=" + 
               firstName + ", lastName=" + lastName + ", role=" + role + 
               ", username=" + username + ", password=" + hashPassword + '}';
    }


    
    
}
