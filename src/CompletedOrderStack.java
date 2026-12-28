public class CompletedOrderStack {
    public static class Node{
        CompletedOrderRecord data;
        Node next;
        
        public Node(CompletedOrderRecord data){
            this.data=data;
            this.next=null;
        }
    }
    public Node top;
    public void push(CompletedOrderRecord record){
        Node newNode = new Node(record);
        newNode.next=top;  //new node link to top node
        top=newNode;    //new node bring to top of the stack
    }
    public CompletedOrderRecord pop(){
        if (top==null){
            return null;
        }
        CompletedOrderRecord removedRecord;
        removedRecord=top.data;
        top=top.next;      
        return removedRecord;
    }
    public CompletedOrderRecord peek(){
        if(top==null){
            return null;
        }
        else{
            return top.data;   // return without top record remove
        }
    }
    public void printStack(){
        Node current;
        current=top;
        while (current !=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}
