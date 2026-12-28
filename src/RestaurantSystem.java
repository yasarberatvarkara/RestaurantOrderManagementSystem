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
        Order existingOrder;
        existingOrder = orderList.findOrder(order.getOrderId());
        if (existingOrder != null ){
            System.out.println("Order ID already exists.");
            return;
        }       
        orderList.addOrder(order);
    }
    public void addFoodRequest(FoodRequest request){
        Order existingOrder ;
        existingOrder = orderList.findOrder(request.orderId);
        if (existingOrder ==null){
            System.out.println("Order ID does not exist.");
            return;
        }
        FoodQueue.Node current;
        current = foodQueue.front;
        while (current !=null){
            if (current.data.orderId == request.orderId){
                System.out.println("Food request already exists.");
                return;
            }
            current=current.next;
        }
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
        long earliestTime = Long.MAX_VALUE ;  //find the most old order, so value is max long
        while (current != null){
            Order order;
            order = orderList.findOrder(current.data.orderId) ;
            if (order !=null && order.getOrderTime() < earliestTime){  // find the priviously created order and give the priority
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
        queueSize = foodQueue.size();  //queue size changeble in loop so keep the begining 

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
    public void printStatistics(){
        int activeOrderCount=0;
        int totalItems=0;
        int completedOrderCount=0;
        long totalWaitingTime=0;
        long maxWaitingTime=0;
        String longestWaitingCustomer="None";
        long currentTime=System.currentTimeMillis();
        OrderList.Node current;
        current=orderList.head;
        while (current != null){
            activeOrderCount++;
            totalItems +=current.data.getItemCount();
            long waitingTime;
            waitingTime=currentTime - current.data.getOrderTime();
            totalWaitingTime += waitingTime;
            if (waitingTime > maxWaitingTime || activeOrderCount ==1){
                maxWaitingTime = waitingTime;
                longestWaitingCustomer = current.data.getCustomerName();
            }
            current=current.next;
        }
        CompletedOrderStack.Node stackCurrent;
        stackCurrent = completedOrderStack.top;
        while (stackCurrent != null){
            completedOrderCount++;
            stackCurrent = stackCurrent.next;
        }
        double averageWaitingTime = 0;
        if (activeOrderCount > 0){
            averageWaitingTime = totalWaitingTime / (60000.0 * activeOrderCount);
        }
        System.out.println("RESTAURANT STATISTICS DASHBOARD");
        System.out.println("Active Orders: "+ activeOrderCount);
        System.out.println("Pending Food Requests: "+ foodQueue.size());
        System.out.println("Completed Orders: "+ completedOrderCount);
        System.out.println("Total Food Items: "+ totalItems);
        System.out.println("Average Waiting Time: "+ averageWaitingTime+ " minutes");
        System.out.println("Longest Waiting Customer: "+ longestWaitingCustomer);
        System.out.println("Maximum Waiting Time: "+ maxWaitingTime / 60000.0+ " minutes");
    }
    public void printLateOrders(){
        long currentTime = System.currentTimeMillis();
        long lateOrderLimit = 1800000; // 30 minutes is boundary 
        int lateOrderCount = 0;
        OrderList.Node current = orderList.head;
        System.out.println("\nLATE ORDER WARNING SYSTEM");
        while (current != null){
            long waitingTime;
            waitingTime = currentTime-current.data.getOrderTime();
            if (waitingTime >= lateOrderLimit){
                lateOrderCount++;
                System.out.println("Order ID: "+ current.data.getOrderId()+" Customer Name: "+ current.data.getCustomerName()+" Waiting Time: "+ waitingTime/60000.0 +" minutes" );
            }
            current = current.next;
        }
        System.out.println("Total Late Orders: "+ lateOrderCount);

    }   




}