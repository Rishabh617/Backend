package IntroToJava.Interface.Jhol;

class Test implements A, B {
    @Override
    public void fun() {
        B.super.fun();
    }
}