package QUEUE.CircularQueue;

import QUEUE.LinearQueue.Queue;

public class QueueException extends RuntimeException{
    public QueueException(String message){
        super(message);
    }

    public static class UseQueue {
        static void main(String[] args) {
            Queue q = new Queue(5);
            q.enqueue(10);
            q.enqueue(20);
            q.enqueue(30);
            q.enqueue(40);
            q.enqueue(50);
            System.out.println("Dequeue : "+q.dequeue());
        }
    }
}
