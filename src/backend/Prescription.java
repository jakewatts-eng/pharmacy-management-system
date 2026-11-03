package backend;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author Jake Watts
 */
public class Prescription {
    private int prescriptionID;
    private Customer customer;
    private Staff issuedBy;
    private String prescribingDoctor;
    private LocalDateTime dateIssued;
    private String status;
    private ArrayList<PrescriptionItem> items;

    public Prescription(int prescriptionID, Customer customer, Staff issuedBy,String prescribingDoctor, LocalDateTime dateIssued, String status, ArrayList<PrescriptionItem> items) {
        this.prescriptionID = prescriptionID;
        this.customer = customer;
        this.issuedBy = issuedBy;
        this.prescribingDoctor = prescribingDoctor;
        this.dateIssued = dateIssued;
        this.status = status;
        this.items = items;
    }

    public Prescription(Customer customer, Staff issuedBy, String prescribingDoctor, LocalDateTime dateIssued, ArrayList<PrescriptionItem> items) {
        this.customer = customer;
        this.issuedBy = issuedBy;
        this.prescribingDoctor = prescribingDoctor;
        this.dateIssued = dateIssued;
        this.status = "PENDING";
        this.items = items;
    }

    public int getPrescriptionID() {
        return prescriptionID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Staff getIssuedBy() {
        return issuedBy;
    }

    public String getPrescribingDoctor() {
        return prescribingDoctor;
    }

    public void setPrescribingDoctor(String prescribingDoctor) {
        this.prescribingDoctor = prescribingDoctor;
    }
    
    

    public LocalDateTime getDateIssued() {
        return dateIssued;
    }

    public String getStatus() {
        return status;
    }
    
     public void setStatus(String newStatus) {
        switch(status){
            case "PENDING":
                if (newStatus.equals("READY_FOR_REVIEW")) {
                    this.status = newStatus;
                    PrescriptionManager.updateStatus(this.prescriptionID, newStatus);
                }else{
                    System.out.println("Invalid transition from PENDING to "
                            +newStatus);
                }
                break;
            case "READY_FOR_REVIEW":
                if (newStatus.equals("DISPENSED")||newStatus.equals("REJECTED")) {
                    this.status = newStatus;
                    PrescriptionManager.updateStatus(this.prescriptionID, newStatus);
                }else{
                    System.out.println("Invalid transition from READY_FOR_REVIEW to "
                            + newStatus);
                }
                break;
            default:
                System.out.println("Prescription is already finalised "
                        + "(status: "+status+"), cannot change.");
        }
    }

    public ArrayList<PrescriptionItem> getItems() {
        return items;
    }
    
    public void addItem(PrescriptionItem item){
        items.add(item);
    }

    @Override
    public String toString() {
        return "Prescription{" + "prescriptionID=" + prescriptionID + 
               ", customer=" + customer + ", issuedBy=" + issuedBy +
               ", prescribingDoctor=" + prescribingDoctor +
               ", dateIssued=" + dateIssued + ", status=" + status + 
               ", items=" + items + '}';
    }

    
    
    
    
    
    
}
