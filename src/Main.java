public class Main {
    public static void main(String[] args){

        OrderList orderList = new OrderList();

        Order order1 = new Order(501, "Berat", 5, 3,System.currentTimeMillis());
        Order order2 = new Order(502, "Efe", 4, 4,System.currentTimeMillis());
        Order order3 = new Order(503, "Sevval", 3, 1,System.currentTimeMillis());
        Order order4 = new Order(504, "Hasan", 2, 3,System.currentTimeMillis());
        Order order5 = new Order(505, "Yasar", 1, 2,System.currentTimeMillis());
        orderList.addOrder(order1);
        orderList.addOrder(order2);  
        orderList.addOrder(order3); 
        orderList.addOrder(order4); 
        orderList.addOrder(order5); 
        
        System.out.println("\nInitial Order List");
        orderList.printList();  
        System.out.println("\nRemoving Order Id:502");    
        orderList.removeOrder(502);
        System.out.println("\nSearch Result for Id:503");
        System.out.println(orderList.findOrder(503));
        System.out.println("\nFinal Order List");
        orderList.printList();



        System.out.println("\nTask 2 - Food Preparation Queue");
        FoodQueue foodQueue = new FoodQueue();

        FoodRequest request1 = new FoodRequest(501, 5, System.currentTimeMillis());
        FoodRequest request2 = new FoodRequest(502, 3, System.currentTimeMillis());
        FoodRequest request3 = new FoodRequest(503, 2, System.currentTimeMillis());
        FoodRequest request4 = new FoodRequest(504, 6, System.currentTimeMillis());
        FoodRequest request5 = new FoodRequest(505, 3, System.currentTimeMillis());
        FoodRequest request6 = new FoodRequest(506, 1, System.currentTimeMillis());
        FoodRequest request7 = new FoodRequest(507, 4, System.currentTimeMillis());
        FoodRequest request8 = new FoodRequest(508, 2, System.currentTimeMillis());
        foodQueue.enqueue(request1);
        foodQueue.enqueue(request2);
        foodQueue.enqueue(request3);
        foodQueue.enqueue(request4);
        foodQueue.enqueue(request5);
        foodQueue.enqueue(request6);
        foodQueue.enqueue(request7);
        foodQueue.enqueue(request8);
        System.out.println("\nInitial Food Queue");
        foodQueue.printQueue();
        System.out.println(foodQueue.size());
        System.out.println("\nProcessed Food Requests");
        System.out.println(foodQueue.dequeue());
        System.out.println(foodQueue.dequeue());
        System.out.println(foodQueue.dequeue());
        System.out.println("\nRemaining Food Queue");
        foodQueue.printQueue();
        System.out.println(foodQueue.size());


        System.out.println("\nTask 3 - Completed Order Stack");
        CompletedOrderStack completedOrderStack= new CompletedOrderStack();
        
        CompletedOrderRecord record1 = new CompletedOrderRecord(501,"Berat",System.currentTimeMillis());
        CompletedOrderRecord record2 = new CompletedOrderRecord(502,"Efe",System.currentTimeMillis());
        CompletedOrderRecord record3 = new CompletedOrderRecord(503,"Sevval",System.currentTimeMillis());
        CompletedOrderRecord record4 = new CompletedOrderRecord(504,"Hasan",System.currentTimeMillis());
        CompletedOrderRecord record5 = new CompletedOrderRecord(505,"Yasar",System.currentTimeMillis());
        completedOrderStack.push(record1);
        completedOrderStack.push(record2);
        completedOrderStack.push(record3);
        completedOrderStack.push(record4);
        completedOrderStack.push(record5);
        System.out.println("\nInitial Completed Order Stack");
        completedOrderStack.printStack();
        System.out.println("\nRemoved Completed Orders");
        System.out.println(completedOrderStack.pop());
        System.out.println(completedOrderStack.pop());
        System.out.println("\nTop Completed Order");
        System.out.println(completedOrderStack.peek());
        System.out.println("\nRemaining Completed Order Stack");
        completedOrderStack.printStack();


        System.out.println("\nTask 4 - Bubble Sort by Waiting Time");
        OrderList sortingList = new OrderList();
        long currentTime;
        currentTime = System.currentTimeMillis();
        
        Order sortOrder1 = new Order(601, "Berat", 5, 3, currentTime - 300000);
        Order sortOrder2 = new Order(602, "Efe", 4, 4, currentTime - 1200000);
        Order sortOrder3 = new Order(603, "Sevval", 3, 1, currentTime - 600000);
        Order sortOrder4 = new Order(604, "Hasan", 2, 3, currentTime - 1800000);
        Order sortOrder5 = new Order(605, "Yasar", 1, 2, currentTime - 900000);
        sortingList.addOrder(sortOrder1);
        sortingList.addOrder(sortOrder2);
        sortingList.addOrder(sortOrder3);
        sortingList.addOrder(sortOrder4);
        sortingList.addOrder(sortOrder5);
        System.out.println("\nBefore Sorting");
        sortingList.printList();
        sortingList.sortByWaitingTime();
        System.out.println("\nAfter Sorting");
        sortingList.printList();


    }
}
    
