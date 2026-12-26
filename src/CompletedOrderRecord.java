public class CompletedOrderRecord {
    public int orderId;
    public String customerName;
    public long  completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

     @Override
    public String toString(){
         return "OrderId: " + orderId +", Customer Name: " + customerName +", Completion Time: "+ completionTime;
    }
}
