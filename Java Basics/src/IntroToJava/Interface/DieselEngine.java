package IntroToJava.Interface;

public class DieselEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Diesel Engine is started");
    }

    @Override
    public void stop() {
        System.out.println("Diesel Engine is stopped");
    }

    @Override
    public void acc() {
        System.out.println("Diesel Engine is accumulated");
    }
}
