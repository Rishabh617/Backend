package threading.NameChangeThread;

public class B extends Thread {
    public B(String name) {
        super(name);
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()
                    +" priority : "
                    + Thread.currentThread().getPriority()
                    +" count : "+i);
        }
    }

    public static void main(String[] args) {
        B t1 = new B("DEMO");
        t1.start();
        t1.setPriority(Thread.MIN_PRIORITY);
        
    }
}
