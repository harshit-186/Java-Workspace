package LinkedList.BadNodeList;

public class UseNode {
    static void main(String[] args) {
        Node first;
        first = new Node();
        first.data = 10;

        Node sec ;
        sec = new Node();
        first.next = sec ;
        sec.data = 20;

        Node third = new Node();
        third.data = 30;
        sec.next=third;
        System.out.println("First : "+first.data +","+ first.next +" Second : "+sec.data+" , Third : "+third.data +","+ third.next);
    }
}
// bad approach...