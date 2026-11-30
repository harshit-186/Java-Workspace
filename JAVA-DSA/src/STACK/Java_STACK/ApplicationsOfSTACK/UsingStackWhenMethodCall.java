package STACK.Java_STACK.ApplicationsOfSTACK;

public class UsingStackWhenMethodCall {
    static void main(String[] args) {
        main(null);
        System.out.println("Bye!");
        //Runs until StackOverFlow Exception comes
        //bcoz it stores return address in Stack to continue code after its comes after method and in this code
        //it calls main() again and again that fulls the Stack when RAM is full gives an Exception
        //it proofs that Stack used to Store Retuirn Address
    }
}
