package Sync;

public class TestSync {
    public static void main(String[] args) {
        TablePrintMethod t = new TablePrintMethod();
        MyThread1 t1 = new MyThread1(t);
        MyThread1 t2 = new MyThread1(t);

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        t1.start();
        t2.start();

        try{
            System.out.println("main thread is waiting");
            t1.join();
            t2.join();
            System.out.println("Main thread is now completed");
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }

    }
}
