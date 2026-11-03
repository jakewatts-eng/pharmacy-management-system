package util;

import java.awt.Color;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.Border;
import com.toedter.calendar.JDateChooser;
import java.util.Date;
import java.time.ZoneId;

/**
 *
 * @author Jake Watts
 */
public class InputValidator {
    private static final Border DEFAULT_BORDER = UIManager.getBorder("TextField.border");
    private static final Border ERROR_BORDER = BorderFactory.createLineBorder(Color.RED);
    
    public static boolean isNotEmpty(JTextField field, JLabel lblStatus)
    {
        String inputField = field.getText().trim();
        if (inputField.isEmpty()) {
            lblStatus.setText("This field cannot be empty");
            field.setBorder(ERROR_BORDER);
            return false;
        }else{
            lblStatus.setText("");
            field.setBorder(DEFAULT_BORDER);
            return true;
        }
    }
    
    public static boolean validateLettersOnly
    (JTextField field, JLabel lblStatus)
    {
        String inputField = field.getText().trim();

        boolean allLetters = true;
        for (int i = 0; i < inputField.length(); i++) {
            char currentChar = inputField.charAt(i);
            if (!Character.isAlphabetic(currentChar)){
                allLetters = false;
            }
        }

        if (!allLetters || inputField.isEmpty()) {
            lblStatus.setText("Only letters are allowed, no numbers or symbols");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        lblStatus.setText("");
        field.setBorder(DEFAULT_BORDER);
        return true;
    }
    
    public static boolean validatePhoneNumber
    (JTextField field, JLabel lblStatus)
    {
            String inputField = field.getText();
            if (inputField.length() != 10) {
                lblStatus.setText("Phone number must be exactly 10 digits");
                field.setBorder(ERROR_BORDER);
                return false;
            }else{
                
                boolean allDigits = true;
                
                for (int i = 0; i < 10; i++) {
                    char currentChar = inputField.charAt(i);
                    if (!Character.isDigit(currentChar)) {
                        allDigits = false;
                    }
                }
                if (!allDigits) {
                    lblStatus.setText("Phone number must contain only digits");
                    field.setBorder(ERROR_BORDER);
                    return false;
                }
                
                lblStatus.setText("");
                field.setBorder(DEFAULT_BORDER);
                return true;
            }
    }
    
    public static boolean validatePositiveInteger
    (JTextField field, JLabel lblStatus) 
    {
        String inputField = field.getText().trim();

        boolean allDigits = true;
        for (int i = 0; i < inputField.length(); i++) {
            char currentChar = inputField.charAt(i);
            if (!Character.isDigit(currentChar)) {
                allDigits = false;
            }
        }

        if (!allDigits || inputField.isEmpty()) {
            lblStatus.setText("Enter a whole number using digits only");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        int value = Integer.parseInt(inputField);

        if (value <= 0) {
            lblStatus.setText("Enter a whole number greater than 0");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        lblStatus.setText("");
        field.setBorder(DEFAULT_BORDER);
        return true;
    }
    
    public static boolean validatePositiveDouble
    (JTextField field, JLabel lblStatus) 
    {
        String inputField = field.getText().trim();

        boolean validFormat = true;
        int dotCount = 0;

        for (int i = 0; i < inputField.length(); i++) {
            char currentChar = inputField.charAt(i);
            if (currentChar == '.') {
                dotCount++;
            } else if (!Character.isDigit(currentChar)) {
                validFormat = false;
            }
        }

        if (!validFormat || dotCount > 1 || inputField.isEmpty()) {
            lblStatus.setText("Enter a valid amount, e.g. 45.99");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        double value = Double.parseDouble(inputField);

        if (value <= 0) {
            lblStatus.setText("Enter an amount greater than 0");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        lblStatus.setText("");
        field.setBorder(DEFAULT_BORDER);
        return true;
    }
    
    public static boolean validatePassword(JTextField field, JLabel lblStatus) {
        String inputField = field.getText();

        if (inputField.length() < 8) {
            lblStatus.setText("Password must be at least 8 characters");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        boolean hasDigit = false;
        boolean hasSpecialChar = false;

        for (int i = 0; i < inputField.length(); i++) {
            char currentChar = inputField.charAt(i);
            if (Character.isDigit(currentChar)) {
                hasDigit = true;
            }
            if (!Character.isAlphabetic(currentChar) &&
                !Character.isDigit(currentChar)) {
                hasSpecialChar = true;
            }
        }

        if (!hasDigit) {
            lblStatus.setText("Password must include at least one number");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        if (!hasSpecialChar) {
            lblStatus.setText("Password must include at least one special character");
            field.setBorder(ERROR_BORDER);
            return false;
        }

        lblStatus.setText("");
        field.setBorder(DEFAULT_BORDER);
        return true;
    }
    
    public static boolean isNotFutureDate(JDateChooser chooser, JLabel lblStatus) {
        Date selectedDate = chooser.getDate();

        if (selectedDate == null) {
            lblStatus.setText("Please select a date");
            chooser.setBorder(ERROR_BORDER);
            return false;
        }

        LocalDate localDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate today = LocalDate.now();

        if (localDate.isAfter(today)) {
            lblStatus.setText("Date cannot be in the future");
            chooser.setBorder(ERROR_BORDER);
            return false;
        }

        lblStatus.setText("Valid");
        chooser.setBorder(DEFAULT_BORDER);
        return true;
    }
    
    public static boolean isValidFutureDate(JDateChooser chooser, JLabel lblStatus) {
        Date selectedDate = chooser.getDate();

        if (selectedDate == null) {
            lblStatus.setText("Please select a date");
            chooser.setBorder(ERROR_BORDER);
            return false;
        }

        LocalDate localDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate today = LocalDate.now();

        if (!localDate.isAfter(today)) {
            lblStatus.setText("Expiry date must be in the future");
            chooser.setBorder(ERROR_BORDER);
            return false;
        }

        lblStatus.setText("Valid");
        chooser.setBorder(DEFAULT_BORDER);
        return true;
    }
    

    
    
  
    
}
