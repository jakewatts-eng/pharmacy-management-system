package backend;

/**
 *
 * @author Jake Watts
 */
public class PrescriptionItem {
    private int prescriptionItemID;
    private Medicine medicine;
    private int quantity;
    private String instructions;

    public PrescriptionItem(int prescriptionItemID, Medicine medicine, int quantity, String instructions) {
        this.prescriptionItemID = prescriptionItemID;
        this.medicine = medicine;
        this.quantity = quantity;
        this.instructions = instructions;
        
    }

    public PrescriptionItem(Medicine medicine, int quantity, String instructions) {
        this.medicine = medicine;
        this.quantity = quantity;
        this.instructions = instructions;
    }

    public int getPrescriptionItemID() {
        return prescriptionItemID;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public void setMedicine(Medicine medicine) {
        this.medicine = medicine;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public double getLineCost(){
        return quantity * medicine.getPrice();
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    @Override
    public String toString() {
        return "PrescriptionItem{" + "prescriptionItemID=" + 
               prescriptionItemID + ", medicine=" + medicine + 
               ", quantity=" + quantity + ", instructions=" + 
               instructions + '}';
    }
    
    
    
    
    
    
    
    
}
