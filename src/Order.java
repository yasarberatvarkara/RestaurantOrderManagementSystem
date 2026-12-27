//Keeps order information
public class Order { 

    private int orderId;
    private String customerName;
    private int tableNumber;
    private int itemCount;
    private long orderTime;

    // Initializes new order with given information.
    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime) {  
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }
    // return private information
    public int getOrderId() {
        return orderId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public int getTableNumber() {
        return tableNumber;
    }
    public int getItemCount() {
        return itemCount;
    }
    public long getOrderTime() {
        return orderTime;
    }
    
    //Return readable order information
    @Override
    public String toString() {
        return "OrderId: " + orderId + ", Customer Name: " + customerName + ", Table number: " + tableNumber + ", Items: " + itemCount + ", Order Time: " +orderTime ;
    } 
}
