package STACK.Java_STACK.EvaluateInfixToPrefix;

import java.util.Scanner;

public class UseExpression {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a valid Prefix Expression: ");
        String prefix = sc.next();
        Expression obj = new Expression(prefix);
        System.out.println("Result is "+obj.evaluate());
    }
}
