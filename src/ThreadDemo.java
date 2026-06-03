class MyThread extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("This is child thread running from main thread");
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        MyThread m1 = new MyThread();
        m1.start();
        // m1.run() == if we don't use the start method, then no multithreading will occur it will behave like a normal program executing function.
        for(int i=0; i<5; i++){
            System.out.println("This is main thread running");
        }
    }
}
