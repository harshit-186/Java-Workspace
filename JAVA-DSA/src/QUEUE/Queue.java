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
            System.out.println("Queue OverFlow..");
            //break
        }
//        rear++;
        arr[++rear]=x;
    }

    public int dequeue(){
        if(front==arr.length){
            System.out.println("Queue UnderFlow..");
        }
        return arr[front++];
    }
    public void display(){
        System.out.println(Arrays.toString(arr));
    }
}
