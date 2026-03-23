package IntroToJava.Polymorphism;

public class Parent {

    protected int x = 20;


        public class parent {

            public parent() {
                System.out.println(x);
            }
        }


    public static void main(String[] args) {

        Parent outer = new Parent();
        Parent.parent inner = outer.new parent();
    }
}