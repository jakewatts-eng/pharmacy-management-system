package backend;

import java.time.LocalDate;

/**
 *
 * @author Jake Watts
 */
public class Medicine {
    private int medicineID;
    private String medicineName;
    private String dosage;
    private int currentStock;
    private int minStockLevel;
    private double price;
    private boolean isControlled;
    private LocalDate expiryDate;
    private String manufacturer;

    public Medicine(int medicineID, String medicineName, String dosage, int currentStock, int minStockLevel, double price, boolean isControlled, LocalDate expiryDate, String manufacturer) {
        this.medicineID = medicineID;
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.currentStock = currentStock;
        this.minStockLevel = minStockLevel;
        this.price = price;
        this.isControlled = isControlled;
        this.expiryDate = expiryDate;
        this.manufacturer = manufacturer;
    }

    public Medicine(String medicineName, String dosage, int currentStock, int minStockLevel, double price, boolean isControlled, LocalDate expiryDate, String manufacturer) {
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.currentStock = currentStock;
        this.minStockLevel = minStockLevel;
        this.price = price;
        this.isControlled = isControlled;
        this.expiryDate = expiryDate;
        this.manufacturer = manufacturer;
    }

    public int getMedicineID() {
        return medicineID;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    public int getMinStockLevel() {
        return minStockLevel;
    }

    public void setMinStockLevel(int minStockLevel) {
        this.minStockLevel = minStockLevel;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isControlled() {
        return isControlled;
    }

    public void setIsControlled(boolean isControlled) {
        this.isControlled = isControlled;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public boolean isInStock(int quantityNeeded){
        return quantityNeeded <= currentStock;
    }
    
    public boolean isExpired(){
        if (expiryDate.isBefore(LocalDate.now()) || expiryDate.isEqual(LocalDate.now())) {
            return true;
        }
        return false;
    }
    
    public boolean needsReordering(){
        return currentStock < minStockLevel;
    }
    
    public boolean reduceStock(int quantity){
        if (quantity <= currentStock) {
            currentStock -= quantity;
            MedicineManager.updateMedicine(this);
            return true;
        }
        return false;
    }
    
    public void increaseStock(int quantity){
        currentStock += quantity;
        MedicineManager.updateMedicine(this);
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return "Medicine{" + "medicineID=" + medicineID + ", medicineName=" + 
               medicineName + ", dosage=" + dosage + ", currentStock=" + 
               currentStock + ", minStockLevel=" + minStockLevel + 
               ", price=" + price + ", isControlled=" + isControlled + 
               ", expiryDate=" + expiryDate + ", manufacturer=" + 
               manufacturer + '}';
    }
    
    


    
    
    
    
}
