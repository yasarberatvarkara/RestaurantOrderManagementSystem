public class FoodRequest {
    public int orderId;
    public int FoodRequestCount;
    public long requestTime;
    
    public FoodRequest (int orderId, int FoodRequestCount, long requestTime){
        this.orderId = orderId;
        this.FoodRequestCount = FoodRequestCount;
        this.requestTime = requestTime;
    }

    @Override
    public String toString(){
         return "OrderId: " + orderId +", Food Request Count: " + FoodRequestCount +", Request Time: "+ requestTime;
    }
}
