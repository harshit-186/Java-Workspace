package STACK.Java_STACK.ApplicationsOfSTACK;

public class ExStackUsingReturnAddress {
    public static void m1(){
        System.out.println("Good Morning");
    }
    public static void m2(){
        m1();
        System.out.println("Good Evening");
    }
    public static void m3(){
        m2();
        System.out.println("Good Night");
    }
    public static void m4(){
        m3();
    }
    static void main(String[] args) {
        m4();
        System.out.println("Bye");
    }
}
