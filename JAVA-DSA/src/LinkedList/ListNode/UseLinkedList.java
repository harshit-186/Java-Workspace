package LinkedList.ListNode;

public class UseLinkedList {
    static void main(String[] args) {
        LinkedList list = new LinkedList();
        //var list = new LinkedList();
        list.append(10);
        list.append(20);
        list.append(30);
        list.append(40);
        list.append(50);

         list.display();
        System.out.println("Deleted : "+list.delete());
        System.out.println("Deleted : "+list.delete());
    }
}
