package IntroToJava.Interface;

public class Car implements Engine,Brake,Media {
    @Override
    public void brake() {
        System.out.println("Normal Braking Car");
    }

    @Override
    public void start() {
        System.out.println("Normal Starting Car");
    }

    @Override
    public void stop() {
        System.out.println("Normal Stopping Car");
    }

    @Override
    public void acc() {
        System.out.println("Normal Accumulating Car");

    }
}
