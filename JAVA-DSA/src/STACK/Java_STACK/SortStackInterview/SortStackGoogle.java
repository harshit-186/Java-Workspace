package STACK.Java_STACK.SortStackInterview;

//import STACK.Custom_STACK.StackExample1.UsingArray.Stack;

import java.util.Stack;

public class SortStackGoogle {
    static void main(String[] args) {
        Stack<Integer> s1 = new Stack();
        s1.push(4);
        s1.push(2);
        s1.push(9);
        s1.push(14);
        s1.push(7);
//        s1.push(48);

        Stack <Integer> s2 = new Stack<>();

        while(!s1.empty()){
            if(s2.empty()){
                s2.push(s1.pop());
            }
            else {
                if(s1.peek()>= s2.peek()){
                    s2.push(s1.pop());
                }
                else {
                    while(!s2.empty() && s2.peek()>s1.peek()){
                        int x = s1.pop();
                        s1.push(s2.pop());
                        s1.push(x);
                    }
                }
            }
        }
        while (!s2.empty()){
            s1.push(s2.pop());
        }
        System.out.println(s1);

    }
}
