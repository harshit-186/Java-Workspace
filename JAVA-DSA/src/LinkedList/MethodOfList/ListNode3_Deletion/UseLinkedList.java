package LinkedList.MethodOfList.ListNode3_Deletion;

public class UseLinkedList {
    static void main(String[] args) {
    LinkedList list = new LinkedList();
        //var list = new LinkedList();
        list.append(10);
        list.append(20);
        list.append(30);
        list.append(40);
        list.append(50);
        list.prepend(60);
        list.prepend(70);

        list.display();
        System.out.println("Remove node 20 : "+list.removeNode(20));
        System.out.println("Nodes before deletion present in list : "+list.countNodes());

        System.out.println("Removed 1st element..! : "+list.removeFirst());
        System.out.println("Removed Last element..! : "+list.removeLast_V1());
        System.out.println("Removed Last element..! : "+list.removeLast_V2());


        System.out.println("Nodes present after deletion in list : "+list.countNodes());
    }
}
