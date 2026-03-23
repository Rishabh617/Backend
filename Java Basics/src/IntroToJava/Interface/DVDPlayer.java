package IntroToJava.Interface;

public class DVDPlayer implements Media{
    @Override
    public void start() {
        System.out.println("DVD Player is started");
    }

    @Override
    public void stop() {
        System.out.println("DVD Player is stopped");
    }
}
