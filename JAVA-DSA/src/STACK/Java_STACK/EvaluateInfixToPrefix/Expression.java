package STACK.Java_STACK.EvaluateInfixToPrefix;

import java.util.Stack;

public class Expression {
    private String prefix;
    public Expression(String prefix){
        this.prefix=prefix;
    }
    public double evaluate(){
        Stack<Double> stack = new Stack<>();
        //right to left traverse in Stack
        for(int i = prefix.length()-1; i>=0; i--){
            char ch = prefix.charAt(i);
                if(Character.isDigit(ch)){
                    double a = ch - '0';
                    stack.push(a);
                }else {
                    double op1 = stack.pop();
                    double op2 = stack.pop();
                    double ans = evaluate(op1, op2, ch);
                    stack.push(ans);
                }
            }
        return  stack.pop();
    }
    private double evaluate(double op1 , double op2 , char ch) {
        double ans = switch (ch) {
            case '+' -> {
                yield op1+op2;
            }
            case '-'->{
                yield op1-op2;
            }
            case '/' -> {
                yield op1/op2;
            }
            case '*'->{
                yield op1*op2;
            }
            case '$'->{
                yield Math.pow(op1,op2);
            }
            case '%'->{
                yield op1%op2;
            }
            default -> {
               yield 0.0;
            }
        };
        return ans;
    }
}
