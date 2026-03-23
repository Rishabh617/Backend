package IntroToJava.Interface;

public class NiceCar {
    private Engine engine;
    public NiceCar(Engine engine) {
        this.engine = engine;
    }
    public void startEngine() {
        engine.start();
    }
    public void stopEngine() {
        engine.stop();
    }
}
