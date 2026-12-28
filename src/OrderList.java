public class OrderList {
    public static class Node{
        Order data;
        Node next;

        public Node(Order data) {
        this.data = data;
        this.next = null;
        }
    }

    public Node head;
    public Node tail;
    public void addOrder(Order o) {
        Node newNode = new Node(o);

        if (head==null){      //if list is empty head and tail be equal to new node
            head=newNode;
            tail=newNode;

        }else {
            tail.next=newNode;
            tail=newNode;
        } 
    }
    public void removeOrder(int id){
        if (head==null){
            return;
        }
        if (head.data.getOrderId()==id){
            head=head.next;
            if (head==null){
                tail=null;
            }
            return;
        }  

    Node current=head;
    while (current.next!=null){
        if (current.next.data.getOrderId()==id){
            if(current.next==tail){   //last node delete, tail updates
                tail=current;
            }
            current.next=current.next.next;
            return;
        }
        current=current.next;
    }

    
    }
    public Order findOrder(int id){
        Node current =head;
        
        while (current !=null){
            if (current.data.getOrderId()==id){
                return current.data;
            }else{
                current=current.next;
            }
        }
        return null;
    }
    public void printList(){
        Node current =head;
        while (current !=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
    public void sortByWaitingTime(){
        if (head==null || head.next==null){
            return;
        }
        boolean swapped;
        do{
            swapped=false;
            Node current;
            current=head;
            while(current.next !=null){
                if (current.data.getOrderTime() >current.next.data.getOrderTime()){ 
                    Order temp;
                    temp=current.data;
                    current.data=current.next.data;
                    current.next.data=temp;
                    swapped=true;
                }
                current=current.next;
            }
        }
        while (swapped); // any swapped end the orders
    }
}
