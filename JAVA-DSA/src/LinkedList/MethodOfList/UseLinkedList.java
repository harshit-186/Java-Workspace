package LinkedList.MethodOfList;

public class UseLinkedList {
    static void main(String[] args) {
        LinkedList.ListNode.LinkedList list = new LinkedList.ListNode.LinkedList();
        //var list = new LinkedList();
        list.append(10);
        list.append(20);
        list.append(30);
        list.append(40);
        list.append(50);

         list.prepend(60);
        list.prepend(70);

         list.display();
        System.out.println("The element 40 at node no. : "+list.searchNode(40) );
        System.out.println("Nodes present in list : "+list.countNodes());
    }
}
