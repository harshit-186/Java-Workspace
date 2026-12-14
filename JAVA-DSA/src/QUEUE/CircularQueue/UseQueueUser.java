package QUEUE.CircularQueue;

import java.util.Scanner;

public class UseQueueUser {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice; int x ;
        Queue queue= new Queue(5);
        do{
            System.out.println("1.Enqueue\n2.Dequeue\n3.Peek()\n4.Exit");
            System.out.println("Enter choice : ");
            choice = sc.nextInt();
            switch (choice){
                case 1->{
                    try{
                        System.out.println("Enter element : ");
                        x = sc.nextInt();
                        queue.enqueue(x);
                        System.out.println("Element inserted successfully");
                    }catch (QUEUE.LinearQueue.QueueException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 2->{
                    try{
                        System.out.println("Element dequeue "+queue.dequeue()+" Successfully");
                    }catch (QUEUE.LinearQueue.QueueException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 3->{
                    try {
                        x = queue.peek();
                        System.out.println("Top Element : " + x);
                    }catch (QueueException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 4->{
                    System.out.println("Thank you!");
                }
                default -> {
                    System.out.println("Wrong Choice, Try Again");
                }
            }
        }while(choice!=4);

    }
}
