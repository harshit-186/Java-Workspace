package STACK.Java_STACK.ConvertingInfixToPrefix.Convert;

import java.util.Scanner;

public class UseConvertor {
        static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a infix expression..");
            String infix = sc.next();
            Convertor cvt = new Convertor(infix);
            cvt.convert();
            cvt.display();
        }
}
