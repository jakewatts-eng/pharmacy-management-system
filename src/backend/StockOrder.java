package backend;

import java.time.LocalDate;

/**
 *
 * @author Jake Watts
 */
public class StockOrder {
    private int orderID;
    private Medicine medicine;
    private Staff orderedBy;
    private String supplierName;
    private int quantityOrdered;
    private LocalDate orderDate;
    private String status;

    public StockOrder(int orderID, Medicine medicine, Staff orderedBy, String supplierName, int quantityOrdered, LocalDate orderDate, String status) {
        this.orderID = orderID;
        this.medicine = medicine;
        this.orderedBy = orderedBy;
        this.supplierName = supplierName;
        this.quantityOrdered = quantityOrdered;
        this.orderDate = orderDate;
        this.status = status;
    }

    public StockOrder(Medicine medicine, Staff orderedBy, String supplierName, int quantityOrdered, LocalDate orderDate) {
        this.medicine = medicine;
        this.orderedBy = orderedBy;
        this.supplierName = supplierName;
        this.quantityOrdered = quantityOrdered;
        this.orderDate = orderDate;
        this.status = "ORDERED";
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String newStatus) {
        switch(status){
            case "ORDERED":
                if (newStatus.equals("RECEIVED")) {
                    this.status = newStatus;
                    StockOrderManager.updateStockOrder(this);   // <-- add this line
                }else{
                    System.out.println("Invalid transition from ORDERED to "
                            + newStatus);
                }
                break;
            case "RECEIVED":
                if (newStatus.equals("RESTOCKED")) {
                    this.status = newStatus;
                    StockOrderManager.updateStockOrder(this);   // <-- add this line
                }else{
                    System.out.println("Invalid transition from RECEIVED to "
                            + newStatus);
                }
                break;
            default:
                System.out.println("Order already finalised");
        }
    }

    public int getOrderID() {
        return orderID;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public Staff getOrderedBy() {
        return orderedBy;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public int getQuantityOrdered() {
        return quantityOrdered;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }
    
    public void markReceived(){
        setStatus("RECEIVED");
    }
    
    public void markRestocked(){
        setStatus("RESTOCKED");
        medicine.increaseStock(quantityOrdered);
    }

    @Override
    public String toString() {
        return "StockOrder{" + "orderID=" + orderID + 
               ", medicine=" + medicine + ", orderedBy=" + 
               orderedBy + ", supplierName=" + supplierName + 
               ", quantityOrdered=" + quantityOrdered + 
               ", orderDate=" + orderDate + ", status=" + status + '}';
    }
    
    
    
    
}
