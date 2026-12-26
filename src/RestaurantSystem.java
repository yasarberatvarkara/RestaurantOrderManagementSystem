public class RestaurantSystem {
    public OrderList orderList;
    public FoodQueue foodQueue;
    public CompletedOrderStack completedOrderStack;
    public RestaurantSystem(){
        orderList = new OrderList() ;
        foodQueue = new FoodQueue();
        completedOrderStack = new CompletedOrderStack();
    }
    public  void  addOrder(Order order){
        orderList.addOrder(order);
    }
    public void addFoodRequest(FoodRequest request){
        foodQueue.enqueue(request);
    }
    public void addCompletedOrder(CompletedOrderRecord record){
        completedOrderStack.push(record);
    }
    public void processFoodRequest(){
        if (foodQueue.size() == 0){
            System.out.println("Food queue is empty.");
            return;
        }
        FoodQueue.Node current = foodQueue.front ;
        FoodRequest priorityRequest = null ;
        long earliestTime = Long.MAX_VALUE ;
        while (current != null){
            Order order;
            order = orderList.findOrder(current.data.orderId) ;
            if (order !=null && order.getOrderTime() < earliestTime){
                earliestTime = order.getOrderTime();
                priorityRequest = current.data;
            }
        current=current.next;
        }
        if (priorityRequest == null){
            System.out.println("No valid food request found.");
            return;
        }
        int queueSize;
        queueSize = foodQueue.size();

        for (int i =0 ; i<queueSize ; i++){
            FoodRequest request;
            request = foodQueue.dequeue();
            if (request != priorityRequest){
                foodQueue.enqueue(request);
            }
        }
        Order processOrder ;
        processOrder = orderList.findOrder(priorityRequest.orderId);
        CompletedOrderRecord record = new CompletedOrderRecord(processOrder.getOrderId(),processOrder.getCustomerName(),System.currentTimeMillis()) ;
        addCompletedOrder(record);
        orderList.removeOrder(processOrder.getOrderId());
    }   
    public void printSystemState(){
        System.out.println("\nActive Orders");
        orderList.printList();
        System.out.println("\nFood Preparation Queue");
        foodQueue.printQueue();
        System.out.println("\nCompleted Orders");
        completedOrderStack.printStack();

    }
    public void sortOrderByWaitingTime(){
        orderList.sortByWaitingTime();
        System.out.println("\nActive Orders Sorted by Waiting Time");
        orderList.printList();
    }


}