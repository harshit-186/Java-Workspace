package STACK.Java_STACK.ParanthesisInfixToPostfix;

import java.util.Stack;

public class Conversion {
    private String infix;
    private String postfix;

    public Conversion(String infix) {
        this.infix = infix;
        postfix ="";
    }

    public int precedence(char op) {
        switch (op) {
            case '$':
                return 3;
            case '*':
            case '/':
            case '%':
                return 2;
            case '+':
            case '-':
                return 1;
            default:
                return 0;
        }
    }

    public void convert() {
        Stack<Character> stack = new Stack<>();
        for (char ch : infix.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                postfix += ch;
            } else {
                if (ch == '(') {
                    stack.push(ch);
                } else if (ch == ')') {
                    while (stack.peek() != '(') {
                        postfix += stack.pop();
                    }
                    stack.pop();
                } else {
                    while (!stack.empty()) {
                        if (stack.peek() == '(') {
                            break;
                        }
                         if (precedence(stack.peek()) >= precedence(ch))
                              postfix += stack.pop();
                        else
                            break;
                    }
                    stack.push(ch);
                }
            }
        }
        while (!stack.empty()) {
            postfix += stack.pop();
        }
    }
    public void display(){
        System.out.println("Infix : " + infix);
        System.out.println("Postfix : " + postfix);
    }
}
