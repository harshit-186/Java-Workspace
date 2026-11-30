package STACK.Java_STACK.EvaluateInfixToPostfix;
import java.util.Scanner;

public class UseExpression {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a valid Postfix Expression: ");
        String postfix = sc.next();
        Expression obj = new Expression(postfix);
        System.out.println("Result is "+obj.evaluate());
    }
}
