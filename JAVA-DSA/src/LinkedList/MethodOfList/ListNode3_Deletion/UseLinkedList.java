package LinkedList.MethodOfList.ListNode3_Deletion;

public class UseLinkedList {
    static void main(String[] args) {
       LinkedList.MethodOfList.ListNode2.LinkedList list = new LinkedList.MethodOfList.ListNode2.LinkedList();
        //var list = new LinkedList();
        list.append(10);
        list.append(20);
        list.append(30);
        list.append(40);
        list.append(50);

         list.prepend(60);
        list.prepend(70);
        list.insert(85);
        list.insert(25);
        list.addPos(3,90);

         list.display();
        System.out.println("The element 40 at node no. : "+list.searchNode(40) );
        System.out.println("Nodes present in list : "+list.countNodes());
    }
}
