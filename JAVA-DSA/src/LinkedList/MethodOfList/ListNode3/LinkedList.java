package LinkedList.MethodOfList.ListNode3;

import LinkedList.MethodOfList.ListNode1.Node;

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

   public int searchNode(int x){
        if(start==null) {
            return 0;
        }
        int pos = 0;
        Node temp = start;
        while(temp!=null){
            pos++;
            if(temp.getData()==x){
                return  pos;
            }
            temp=temp.getNext();
        }
        return -1;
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

   public void addPos(int pos,int x){
        int count = countNodes();
        if(pos<0 || pos>count){
            throw new IllegalArgumentException("Invalid positiom");
        }
        Node p = new Node(x);
        if(pos==0){
            p.setNext(start);
            start=p;
            return;
        }
        int i = 0;
        Node temp = start;
        while(i<pos-1){
            temp = temp.getNext();
            i++;
        }
        p.setNext(temp.getNext());
        temp.setNext(p);
   }

   public void insert(int x){
        //sorting way
       Node p = new Node(x);
       if(start==null){
           start=p;
           return;
       }
       if(x<=start.getData()){
           p.setNext(start);
           start=p;
           return;
       }
       Node temp = start;
       Node prev = null;
       while(temp!=null && temp.getData()<=x){
           prev = temp;
           temp=temp.getNext();
       }
       prev.setNext(p);
       p.setNext(temp);
   }

}
