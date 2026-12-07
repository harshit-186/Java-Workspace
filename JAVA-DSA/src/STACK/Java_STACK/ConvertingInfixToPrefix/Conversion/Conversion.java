package STACK.Java_STACK.ConvertingInfixToPrefix.Conversion;

import java.util.Stack;

public class Conversion {
    private String infix;
    private String prefix;

    public Conversion(String infix) {
        this.infix = infix;
        prefix = "";
    }

    public int precedence(char op) {
        switch (op) {
            case '$':
                return 3;
            case '%':
            case '*':
            case '/':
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
        for (int i = infix.length() - 1; i >= 0; i--) {
            char ch = infix.charAt(i);
            if (Character.isLetterOrDigit(ch))
                prefix += ch;
            else {
                while (!stack.empty()) {
                    if (precedence(ch) > precedence(stack.peek()))
                        break;
                    else
                        prefix += stack.pop();
                }
                stack.push(ch);
            }
        }
        while (!stack.empty()) {
            prefix += stack.pop();
        }
        prefix = new StringBuilder(prefix).reverse().toString();
    }
    public void display(){
        System.out.println("Infix : "+infix);
        System.out.println("Prefix : "+prefix);
    }
}
