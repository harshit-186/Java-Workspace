package STACK.Java_STACK;

import java.util.Iterator;
import java.util.Stack;

public class StackAsList {
    static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        Iterator<Integer> it = stack.iterator();
        while(it.hasNext()){
            int x = it.next();
            System.out.println(x);
        }
        // output gives as Arraylist order not as Stack
        //polymorphic behaviour
    }
}
