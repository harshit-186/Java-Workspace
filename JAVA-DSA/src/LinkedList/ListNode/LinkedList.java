package LinkedList.ListNode;

public class LinkedList {
    private Node start;
    public LinkedList(){
        this.start=null;
    }
    public void append(int x ){
        Node p = new Node(x);
        if(start == null){
            start = p;
            return;
        }
        Node temp = start;
        while(temp.getNext()!=null){
            temp=temp.getNext();
        }
        temp.setNext(p);
    }

    public void display(){
        if(start==null){
            System.out.println("No element in LinkedList");
            return;
        }
        Node temp = start;
        while(temp.getNext()!=null){
            System.out.println("Data : "+temp.getData());
            temp=temp.getNext();
        }
        System.out.println("Data : "+temp.getData());
    }
}
