class MyRunThread extends Thread{
    @Override
    public void run() {
        super.run(); // the body is empty this the thread is created but nothing prints or showed.
    }
}

public class RunnotOverride {
    public static void main(String[] args) {
        MyRunThread r1 = new MyRunThread();
        r1.start();
        System.out.println("This is the main thread");
    }
}
