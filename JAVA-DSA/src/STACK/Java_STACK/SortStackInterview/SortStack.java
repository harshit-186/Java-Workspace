package STACK.Java_STACK.SortStackInterview;

import java.util.Stack;

public class SortStack {
    public static void sort(Stack<Integer> s1){
        Stack<Integer> s2 = new Stack<>();
        while(!s1.empty()){
            int x = s1.pop();
            while(!s2.empty() && s2.peek()>x){
                s1.push(s2.pop());
            }
            s2.push(x);
        }
//        System.out.println(s2);
        while (!s2.empty()){
            s1.push(s2.pop());
        }
    }

    static void main(String[] args) {
        Stack<Integer> s1 = new Stack();
        s1.push(4);
        s1.push(2);
        s1.push(9);
        s1.push(14);
        s1.push(7);
        System.out.println("Before Sorting : "+s1);
        sort(s1);
        System.out.println("After Sorting: "+s1);
    }
}
