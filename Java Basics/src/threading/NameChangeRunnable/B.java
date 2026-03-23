package threading.NameChangeRunnable;

public class B extends A implements Runnable {

    public B() {
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()
                    +" priority : "
                    + Thread.currentThread().getPriority()
                    +" count : "+i);
        }

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        B b = new B();
        Thread t1 = new Thread(b,"DEMO");
        t1.start();
        t1.setPriority(Thread.MIN_PRIORITY);
    }
}