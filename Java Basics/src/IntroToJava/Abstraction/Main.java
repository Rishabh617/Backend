package IntroToJava.Abstraction;

public class Main {
    public static void main(String[] args) {
        Son s = new Son();
        Daughter d = new Daughter();
        s.partner();
        d.partner();
        s.career();
        d.career();
    }
}
