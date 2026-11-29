package STACK.Java_STACK;

import java.util.Stack;

public class StackAsStack {
    static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        while(!stack.empty()){
            int x = stack.pop();
            System.out.println(x);
        }
        // gives output as LIFO order which is act as Stack
    }
}
