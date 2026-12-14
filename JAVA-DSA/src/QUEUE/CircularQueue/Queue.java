package QUEUE.CircularQueue;

public class Queue {
    private int[] arr ;
    private int rear, front;
    public Queue(int size){
        arr = new int[size];
        front = -1;
        rear = -1;
    }
    public void enqueue(int x ){
        if((rear== arr.length-1 && front==0)||(rear+1==front)){
            //QueueException ex = new QueueException("Stack Overflow");
            //throw ex;
            throw new QUEUE.LinearQueue.QueueException("Stack Overflow");
        }
        if(rear== arr.length-1)
            rear=0;
        else
            rear++;
        arr[rear]=x;
        if(front==-1){
            front=0;
        }
    }

    public int dequeue(){
        if(front==-1){
            throw new QUEUE.LinearQueue.QueueException("Stack Underflow");
        }
         int x = arr[front];
        if(front == rear)
            front=rear=-1;
        else if (front== arr.length-1) {
            front=0;
        }
        else
            front++;
        return x;
    }

    public int peek(){
        if(front==-1){
            throw new QueueException("Stack Underflow");
        }
        return arr[front];
    }
}
