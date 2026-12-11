package QUEUE;

public class UseQueue {
    static void main(String[] args) {
        Queue q = new Queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.display();
        System.out.println("Dequeue : "+q.dequeue()
        );
    }
}
