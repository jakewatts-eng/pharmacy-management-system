package backend;

import java.time.LocalDate;

/**
 *
 * @author Jake Watts
 */
public class Customer {
    
    private int customerID;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String contactNumber;
    private String[] allergies;

    public Customer(int customerID, String firstName, String lastName, LocalDate dateOfBirth, String contactNumber, String allergiesString) {
        this.customerID = customerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.contactNumber = contactNumber;
        this.allergies = parseAllergies(allergiesString);
    }
    
    

    public Customer(String firstName, String lastName, LocalDate dateOfBirth, String contactNumber, String allergiesString) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.contactNumber = contactNumber;
        this.allergies = parseAllergies(allergiesString);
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

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String[] getAllergies() {
        return allergies;
    }

    public void setAllergies(String[] allergies) {
        this.allergies = allergies;
    }
    
    public String getAllergiesAsString(){
        
        return String.join(";", allergies);
        
    }
    
    private String[] parseAllergies(String allergiesString){
        String[] allergyParts = allergiesString.split(";");
        String[] tempAllergies = new String[allergyParts.length];
        for (int i = 0; i < allergyParts.length; i++) {
            tempAllergies[i] = allergyParts[i].trim();
        }
        return tempAllergies;
    }
    
    public boolean hasAllergy(String ingredient){
        for (int i = 0; i < allergies.length; i++) {
            if (ingredient.equalsIgnoreCase(allergies[i])) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Customer{" + "customerID=" + customerID + 
               ", firstName=" + firstName + 
               ", lastName=" + lastName + ", dateOfBirth=" + dateOfBirth + 
               ", contactNumber=" + contactNumber + ", allergies=" + 
               allergies + '}';
    }
    
    
    
    
    
}
