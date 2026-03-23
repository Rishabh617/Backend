package IntroToJava.Interface;

public class Main {
    public static void main(String[] args) {
        NiceCar kar = new NiceCar(new DieselEngine());
        kar.startEngine();
        kar.stopEngine();
        NiceCar kar2 = new NiceCar(new DieselEngine());
        kar2.startEngine();
        kar2.stopEngine();

    }
}
