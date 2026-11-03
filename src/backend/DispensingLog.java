package backend;

import java.time.LocalDateTime;

/**
 *
 * @author Jake Watts
 */
public class DispensingLog {
    private int logID;
    private Prescription prescription;
    private Staff staff;
    private LocalDateTime timestamp;
    private String outcome;
    public DispensingLog(int logID, Prescription prescription, Staff staff, LocalDateTime timestamp, String outcome) {
        this.logID = logID;
        this.prescription = prescription;
        this.staff = staff;
        this.timestamp = timestamp;
        this.outcome = outcome;
    }    

    public DispensingLog(Prescription prescription, Staff staff, String outcome) {
        this.prescription = prescription;
        this.staff = staff;
        this.timestamp = LocalDateTime.now();
        this.outcome = outcome;
    }

    public int getLogID() {
        return logID;
    }

    public Prescription getPrescription() {
        return prescription;
    }

    public Staff getStaff() {
        return staff;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getOutcome() {
        return outcome;
    }
    
    @Override
    public String toString() {
        return "DispensingLog{" + "logID=" + logID + 
               ", prescription=" + prescription + 
               ", staff=" + staff + ", timestamp=" + timestamp +
               ", outcome=" + outcome + '}';
    }

    
    
    
    
    
}
