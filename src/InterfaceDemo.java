class MyTask implements Runnable{

    @Override
    public void run() {
        System.out.println("Runnable....");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        //interfaces ke objects allowed nhi hai java mein banana.
        Thread t = new Thread(new MyTask());
        t.start();
    }
}
