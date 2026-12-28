package LinkedList.CircularLinkedList.Methods;


public class AppendList {
//    private Node start;
    public void append(int x ){
//        Node p = new Node(x);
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
}
