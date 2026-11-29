package STACK.Java_STACK.StackMethods;

import java.util.Stack;

public class SearchMethod {
    static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);//5
        stack.push(20);//4
        stack.push(30);//3
        stack.push(40);//2
        stack.push(50);//1
        // gives the index of given object that it it how much far from top element
        int x = stack.search(20);
        System.out.println(x);
        System.out.println(stack.search(10));
        System.out.println(stack.search(50));
    }
}
