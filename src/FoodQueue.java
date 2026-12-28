public class FoodQueue {
    public static class Node{
        FoodRequest data;
        Node next;

        public Node (FoodRequest data){
            this.data=data;
            this.next=null;
        }
    }
    public Node front;
    public Node rear;
    public int size;

    public void enqueue(FoodRequest request){  
        Node newNode = new Node(request);
        if (front==null){
            front=newNode;
            rear=newNode;
        }
        else{
            rear.next=newNode;   //new node link last node, update rear
            rear=newNode;
        }
        size++;
    }
    public FoodRequest dequeue(){
        if (front==null){
            return null;
        }

        FoodRequest removedRequest;
        removedRequest=front.data;
        front=front.next;      //first request remove and front update to next node

        if (front==null){
            rear=null;    // if queue is empty, equals to null 
        }
        size--;
        return removedRequest;
    }
    public int size(){
        return size;
    }
    public void printQueue(){
        Node current;
        current=front;
        
        while (current !=null){
            System.out.println(current.data);
            current=current.next;
        }
    }

    
}
