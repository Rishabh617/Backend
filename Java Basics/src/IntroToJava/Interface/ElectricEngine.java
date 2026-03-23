package IntroToJava.Interface;

public class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("ElectricEngine is started");
    }

    @Override
    public void stop() {
        System.out.println("ElectricEngine is stopped");
    }

    @Override
    public void acc() {
        System.out.println("ElectricEngine is accumulated");
    }
}
