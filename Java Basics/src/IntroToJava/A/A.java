package IntroToJava.A;
public class A {

        int x = 10;
        static void show() {
            A t1 = new A();
            A t2 = new A();
            System.out.println(t1.x);
            t2.x = 12;
            System.out.println(t2.x);
            System.out.println(t1.x);



    }
    public static void main(String[] args) {
        show();
    }
  }
