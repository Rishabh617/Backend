package threading;

public class Test implements Runnable {
    @Override
    public void run() {
        System.out.println("running");
        try {
            Thread.sleep(1500);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Test t = new Test();
        Thread thread = new Thread(t);
        System.out.println(thread.getState());
        thread.start();
        System.out.println(thread.getState());
        Thread.sleep(100);
        System.out.println(thread.getState());
        thread.join();
        System.out.println(thread.getState());
    }
}
