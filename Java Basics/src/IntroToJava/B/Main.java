package IntroToJava.B;
import IntroToJava.A.A;
public class Main {
static int a = 5;
static int b;
static{
    b = 4;
}
    public static void main(String[] args) {
    Main m = new Main();
        Main m1 = new Main();
        Main m2 = new Main();
        m1.a = 10;
        System.out.println(m2.a);


    }
}
