package QUEUE;

import java.util.Arrays;

public class Queue {
    private int[] arr ;
    private int rear, front;
    public Queue(int size){
        arr = new int[size];
        front = 0;
        rear = -1;
    }
    public void enqueue(int x ){
        if(rear== arr.length-1){
            //QueueException ex = new QueueException("Stack Overflow");
            //throw ex;
            throw new QueueException("Stack Overflow");
        }
        rear++;
        arr[rear]=x;
    }

    public int dequeue(){
        if(front>rear){
            throw new QueueException("Stack Underflow");
        }
         int x = arr[front];
        front++;
        return x;
    }

    public int peek(){
        if(front>rear){
            throw new QueueException("Stack Underflow");
        }
        return arr[front];
    }
}
