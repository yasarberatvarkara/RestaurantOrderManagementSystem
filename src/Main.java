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
    }

}
    
