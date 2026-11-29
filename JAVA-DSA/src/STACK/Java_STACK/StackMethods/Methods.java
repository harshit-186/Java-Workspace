package STACK.Java_STACK.StackMethods;

import java.util.Stack;

public class Methods {
    static void main(String[] args) {
        Stack <Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(12);
        stack.push(13);
        stack.push(14);
        stack.push(15);//push item into Stack
        System.out.println("Is Stack is empty "+ stack.empty());//false
        System.out.println(stack.pop());
        System.out.println(stack.pop());//deletes the top element and return it
        System.out.println("Top element "+stack.peek());
        System.out.println("Top s ye item kitni(index dur) dur h "+stack.search(1));
    }
}
