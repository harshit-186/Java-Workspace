package STACK.Java_STACK.ConvertingInfixToPrefix.Conversion;


import java.util.Scanner;

public class UseConversion {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a infix expression..");
        String infix = sc.next();
        Conversion cvt = new Conversion(infix);
        cvt.convert();
        cvt.display();
    }
}
