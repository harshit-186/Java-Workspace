package STACK.Java_STACK.CovertingInfixToPostfix.Convertor;

import java.util.Stack;

public class Convertor {
    private String infix;
    private String postfix;
    public Convertor(String infix){
        this.infix=infix;
        postfix="";
    }
public int precedence(char op1 , char op2){
        if(op1=='$'){
            return 0;
        }
        else if(op2=='$'){
                return 1;
        }else if (op1=='*' || op1=='/' || op1=='%'){
            return 0;
        }
        else if (op2=='*' || op2=='/' || op2=='%'){
            return 1;
        }
        else{
                return 0;
        }
}
public void convert(){
    Stack<Character> stack = new Stack<>();
        for(char ch:infix.toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                postfix+=ch;
            }else{
                while(!stack.empty()){
                    int result = precedence(stack.peek(),ch);
                    if(result==1){
                        break;
                    }
                    else{
                        postfix+=stack.pop();
                    }
                }
                stack.push(ch);
            }
        }
        while(!stack.empty()){
            postfix+=stack.pop();
        }
}
public void display(){
    System.out.println("Infix : "+infix);
    System.out.println("Postfix : "+postfix);
}
}
