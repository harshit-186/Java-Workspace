package STACK.Java_STACK.CovertingInfixToPostfix;

//import STACK.Custom_STACK.StackExample1.UsingArray.Stack;

import java.util.Stack;

public class Convertor {
    private String infix;
    private String postfix;
    public Convertor(String infix){
        this.infix=infix;
        postfix="";
    }
public int precedence(){
        return 0;
}
public void convert(){
    Stack<Character> stack = new Stack<>();
        for(char ch:infix.toCharArray()){

        }
}
}
