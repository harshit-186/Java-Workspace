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
    public void removeFirst(){
        if(start==null){
            System.out.println("List is Empty");
            return;
        }
        if(start.getNext()==null){
            start = null;
            return;
        }
        Node temp = start ;
        start = temp.getNext();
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
