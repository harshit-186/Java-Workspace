package LinkedList.MethodOfList.ListNode3_Deletion;

import LinkedList.MethodOfList.ListNode1.Node;

public class LinkedList {
    private Node start;
    public LinkedList(){
        this.start=null;
    }

    public void display(){
        if(start==null){
            System.out.println("No element in LinkedList");
            return;
        }
        Node temp = start;
        while(temp!=null){
            System.out.println("Data : "+temp.getData());
            temp=temp.getNext();
        }
    }
    public void prepend(int x){
        Node p = new Node(x);
        p.setNext(start);
        start=p;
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
    public int removeFirst(){
        if(start==null){
            throw new IllegalStateException("List is Empty!");
        }
        int x = start.getData();
//        System.out.println("Removed 1st element..! : "+x);
        start = start.getNext();
        return x;
//        if(start.getNext()==null){
//            start = null;
//            return;
//        }
//        Node temp = start ;
//        start = temp.getNext();
    }
     // with two pointer use
    public int removeLast_V1(){
        if(start==null){
            throw new IllegalStateException("List is Empty!");
        }
        if(start.getNext()==null){
            int x = start.getData();
            start=null;
            return x;
        }
        Node temp,prev;
        temp=start;
        prev = null;
        while(temp.getNext()!=null){
            prev=temp;
            temp=temp.getNext();
        }
        int x=temp.getData();
        prev.setNext(null);
        return x;
    }
     // with one pointer use
    public int removeLast_V2(){
        if(start==null){
            throw new IllegalStateException("List is Empty!");
        }
        if(start.getNext()==null){
            int x = start.getData();
            start=null;
            return x;
        }
        Node temp;
        temp=start;
//       Node prev = null;
        while(temp.getNext().getNext()!=null){
//            prev=temp;
            temp=temp.getNext();
        }
        int x=temp.getNext().getData();
        temp.setNext(null);
//        prev.setNext(null);
        return x;
    }

    public boolean removeNode(int x){
        if(start==null){
            return false;
        }
        if(start.getData()==x){
            start=start.getNext();
            return true;
        }
        Node temp = start;
        Node prev = null;
        while(temp!=null && temp.getData()!=x){
            prev=temp;
            temp=temp.getNext();
        }
        if(temp==null){
            return false;
        }
        prev.setNext(temp.getNext());
         return true;
    }

   public int countNodes(){
        int count = 0;
        Node temp = start;
        while(temp!=null){
            temp = temp.getNext();
            count++;
        }
        return count;
   }


}
