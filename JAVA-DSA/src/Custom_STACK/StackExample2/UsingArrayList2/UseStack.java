package Custom_STACK.StackExample2.UsingArrayList2;

import Custom_STACK.StackExample1.UsingArray.StackException;

public class UseStack {
    static void main(String[] args) {
        int x = 10;
        Stack stack = new Stack();
        try {
            for (int i = 1; i <= 6; i++) {
                stack.push(x);
                System.out.println("Pushed : " + x);
                x += 10;
            }
        }catch (Custom_STACK.StackExample1.UsingArray.StackException ex){
            System.out.println(ex.getMessage());
        }
        System.out.println("Top element : "+stack.peek());
        try{
            for(int i = 1 ; i <=6 ; i++) {
                x = stack.pop();
                System.out.println("Popped element : " + x);
            }
        }catch(StackException ex){
            System.out.println(ex.getMessage());
        }
    }
}
